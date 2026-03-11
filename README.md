# 🦾 Autonomous Inverse Kinematics (IK) Tentacle

![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=java&logoColor=white)
![Robotics](https://img.shields.io/badge/Robotics-Kinematics-007396?style=for-the-badge)
![Math](https://img.shields.io/badge/Math-Trigonometry-4CAF50?style=for-the-badge)

A fully autonomous, real-time 2D Inverse Kinematics (IK) engine built from scratch in Java. This project simulates the complex joint movements of a robotic arm or biological tentacle using the FABRIK (Forward And Backward Reaching Inverse Kinematics) algorithm.

## 🤖 AI & Physics Showcase

![Simulation Demo](IKGif.gif)

## ✨ Key Mechanics & Algorithms

- **FABRIK Algorithm:** Implements a two-pass (forward and backward) iterative solver to calculate joint positions without relying on heavy matrix inversions.
- **Autonomous Target Tracking:** Features a self-propelled target with edge-bouncing physics that the IK system tracks and intercepts in real-time.
- **Segmented Vector Math:** Each bone (segment) calculates its own position and heading using pure trigonometry (`Math.atan2`, `Math.cos`, `Math.sin`) and custom 2D Vectors.
- **Procedural Gradient Rendering:** The segments are drawn with an anti-aliased, procedural color gradient to visualize the root-to-tip hierarchy clearly.

## 💻 How to Run

1. Clone the repository and compile the Java files:
   ```bash
   git clone [https://github.com/0zan0cak/IK-Tentacle-Java.git](https://github.com/0zan0cak/IK-Tentacle-Java.git)
   javac KinematicTentacle.java Segment.java Vector2D.java
   ```
