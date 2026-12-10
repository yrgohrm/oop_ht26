/*

Fuel required to launch a given module is based on its mass. Specifically, to
find the fuel required for a module, take its mass, divide by three, round down,
and subtract 2.

1. läs in varje rad
2. konvertera till heltal
3. gör uträkning enligt ovan
4. summera alla

 */

import java.io.*;

void main() throws IOException {
    var res = Files.lines(Path.of("day1_input.txt"))
            .mapToInt(Integer::parseInt)
            .map(val -> val / 3 - 2)
            .map(this::calculateExtraFuel)
            .sum();
    System.out.println(res);
}

int calculateExtraFuel(int fuel) {
    int sum = fuel;
    int lastMass = fuel;
    while (true) {
        int newMass = (lastMass / 3) - 2;
        if (newMass <= 0) {
            break;
        }

        sum += newMass;
        lastMass = newMass;
    }
    return sum;
}

void xxxmain() throws IOException {

    var lines = Files.readAllLines(Path.of("day1_input.txt"));
    long sum = 0;
    for (String line : lines) {
        int val = Integer.parseInt(line);
        int res = (val / 3) - 2;
        sum += res;

        long lastMass = res;
        while (true) {
            long newMass = (lastMass / 3) - 2;
            if (newMass <= 0) {
                break;
            }

            sum += newMass;
            lastMass = newMass;
        }
    }

    System.out.println(sum);
}

// 34 241