public class SafeLockNoLoop {
    int dialPositions = 50;
    int stoppedAtZeroCounter = 0;
    int passedToZeroCounter = 0;
    final int SIZE = 100;
    int notAdjusterDialPosition;
    int numberOfChanges = 0;

    void makeRotations(String rotation) {
        char rotationDirection = rotation.charAt(0);
        int rotationClick = Integer.parseInt(rotation.substring(1));

        if (rotationDirection == 'R') {
            notAdjusterDialPosition = dialPositions + rotationClick;
            passedToZeroCounter += (notAdjusterDialPosition / SIZE);
            dialPositions = notAdjusterDialPosition % SIZE;
        } else if (rotationDirection == 'L') {
            notAdjusterDialPosition = dialPositions - rotationClick;
            double division = (double) (notAdjusterDialPosition + 1) / SIZE;
            int currentPasses = (int) -Math.floor(division);
            if (currentPasses < 0) currentPasses = 0;
            passedToZeroCounter += currentPasses;
            dialPositions = (notAdjusterDialPosition % SIZE + SIZE) % SIZE;
        }
        numberOfChanges++;
        if (dialPositions == 0) {
            stoppedAtZeroCounter++;
        }
    }
}
