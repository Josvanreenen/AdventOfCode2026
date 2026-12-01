//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() throws IOException {
    var counts = Files.readAllLines(Path.of("resources", "numbers.txt"))
            .stream()
            .map(Integer::parseInt)
            .collect(Collectors.groupingBy(number -> number, Collectors.counting()));

    long product = counts.entrySet().stream()
            .sorted(Comparator.<Map.Entry<Integer, Long>>comparingLong(Map.Entry::getValue)
                    .reversed()
                    .thenComparingInt(Map.Entry::getKey))
            .limit(3)
            .mapToLong(Map.Entry::getKey)
            .reduce(1L, Math::multiplyExact);

    System.out.println(product);
}

