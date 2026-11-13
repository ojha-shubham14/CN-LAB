
#include <bits/stdc++.h>
using namespace std;

int main() {
    int w, f, frames[50];

    cout << "Enter the window size: ";
    cin >> w;

    cout << "Enter the number of frames to transmit: ";
    cin >> f;

    cout << "Enter the frames: ";
    for (int i = 0; i < f; i++) {
        cin >> frames[i];
    }

    cout << "\nWith Sliding Window Protocol, the frames will be sent in the following manner, assuming no corruption:\n\n";

    cout << "After sending frames at each stage, sender waits for the acknowledgment sent by the receiver.\n\n";

    for (int i = 0; i < f; i++) {
        cout << frames[i] << " ";

        if ((i + 1) % w == 0 || i == f - 1) {
            cout << "\nAcknowledgment of above frames sent is received by the sender.\n\n";
        }
    }

    return 0;
}
