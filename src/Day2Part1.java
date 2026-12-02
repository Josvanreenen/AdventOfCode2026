void main(){
    // Using a classic accumulator this time
    String waypointSequence = "roygbv";
    String instructions = "gbvbgrrrbvvrggrrrrborrbgooboooooborgbbborgbrvoobrovbobbrvobvvbvbvobrbbrrvrobrvrborbbvrrgvvvgrrbvbrbvoobrbbgrvrrbbrrrrobbvbbbbvgbrvrgbrobbvrbbrrrrbrvbrbbrogbbbvrbrvbgrrrgrobrgrrvvbvrbbrobobroobovrrggorbrbobbbrgbvbrrrbrrrvgbrvbggbrbrrorbrbbbbrbbvgrobooborvrbogbrvovbgvvbbbbvbbrrbbbgvbggobrgoobbovbbrrgrvvrroobbgbvbrovbgvvbbrrovbrvrgrrbbroboobbogbrgbobvrrbbrrrrbbrvbogvobbvbgvbborvorborrrrbvrrborbbbgbbvobobobvbvgrrbbgvroogbbovvrvoooogrgrbbgbrbgggbrorbrorrbbovbvbrrbgrbrgobboobgororboorbrvrobvgbrbbvorbgbrrgbgvvrobrrrgbvrrbvogbvoobbvbobvvobgvrbbbobovrbvbgrrbbborrrrgorrrvogrrobrgvrbbobbgbgbrrrrvvggoborrbbrrgbbbrvbbbobrrbgovbgbrgrbrobvorbovbgobrvgbbvorrvobbgvbrrogggrrbggbbbrbobbvorbborrvrgbgbbgobbogbbrrvbrrbrbbogrbvoobrrbbbrorbbbgobrgobogbrgboroogrgorrbbbggbroorrbggbrrorrvbgvrbbbrobbbrbbgrbbvrrgrbbvrborobgrobrovgggrbboorrvrvrrrvoogbobbogrrrorrrbvrboorvgbbrbrboroorrggorovvvobbgorrrbbbgbrbvbrooorbbgrbvooorvbvovo";
    int travelled = getTravelled(instructions, waypointSequence);
    System.out.println(travelled);

    //Now for part 2 we need to reorder the puzzle instructions to get the longest distances
    String sortedInstructions = sorted(instructions, waypointSequence);
    int travelledLonger = getTravelled(sortedInstructions, waypointSequence);
    System.out.println(travelledLonger);
}

private static String sorted(String instructions, String waypointSequence){
    int[] remainingByColor = new int[waypointSequence.length()];
    for (int i = 0; i < instructions.length(); i++) {
        int colorPosition = waypointSequence.indexOf(instructions.charAt(i));
        remainingByColor[colorPosition]++;
    }

    StringBuilder result = new StringBuilder();
    int currentPosition = 0;
    int remainingInstructions = instructions.length();

    while (remainingInstructions > 0) {
        int bestPosition = getBestPosition(waypointSequence, remainingByColor, currentPosition);

        result.append(waypointSequence.charAt(bestPosition));
        currentPosition = bestPosition;
        remainingByColor[bestPosition]--;
        remainingInstructions--;
    }

    return result.toString();
}

private static int getBestPosition(String waypointSequence, int[] remainingByColor, int currentPosition) {
    int bestPosition = -1;
    int bestDistance = -1;

    for (int position = 0; position < remainingByColor.length; position++) {
        if (remainingByColor[position] == 0) {
            continue;
        }

        int distance = (position - currentPosition + waypointSequence.length())
                % waypointSequence.length();
        if (distance == 0) {
            distance = waypointSequence.length();
        }

        if (distance > bestDistance) {
            bestDistance = distance;
            bestPosition = position;
        }
    }
    return bestPosition;
}

private static int getTravelled(String instructions, String waypointSequence) {
    int travelled = 0;
    int currentPosition = 0;

    for (int i = 0; i < instructions.length(); i++) {
        char targetColor = instructions.charAt(i);
        int targetPosition = waypointSequence.indexOf(targetColor);

        int distance = targetPosition - currentPosition;
        if (distance <= 0) {
            distance += waypointSequence.length();
        }

        travelled += distance;          // accumulator
        currentPosition = targetPosition; // robot is now at this color
    }
    return travelled;
}