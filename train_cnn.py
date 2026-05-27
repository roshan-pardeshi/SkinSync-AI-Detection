import tensorflow as tf
from tensorflow.keras import layers, models
import numpy as np
import os

# 1. Define the CNN Model architecture
def create_model():
    model = models.Sequential([
        layers.Conv2D(32, (3, 3), activation='relu', input_shape=(224, 224, 3)),
        layers.MaxPooling2D((2, 2)),
        layers.Conv2D(64, (3, 3), activation='relu'),
        layers.MaxPooling2D((2, 2)),
        layers.Conv2D(128, (3, 3), activation='relu'),
        layers.MaxPooling2D((2, 2)),
        layers.Flatten(),
        layers.Dense(128, activation='relu'),
        layers.Dropout(0.5),
        layers.Dense(7, activation='softmax') # 7 Classes: Acne, Dark Spots, etc.
    ])
    model.compile(optimizer='adam',
                  loss='sparse_categorical_crossentropy',
                  metrics=['accuracy'])
    return model

print("Creating Model...")
model = create_model()

# 2. Mock Training Data (Replace with real dataset using ImageDataGenerator)
print("Training Model (Mock Data)...")
x_train = np.random.rand(10, 224, 224, 3)
y_train = np.random.randint(0, 7, 10)
model.fit(x_train, y_train, epochs=1, verbose=0)

# 3. Convert to TensorFlow Lite
print("Converting to TFLite...")
converter = tf.lite.TFLiteConverter.from_keras_model(model)
tflite_model = converter.convert()

# 4. Save the Model
output_path = 'model.tflite'
with open(output_path, 'wb') as f:
    f.write(tflite_model)

print(f"Model successfully saved to {output_path}")
print("Please copy this file to: app/src/main/assets/model.tflite")
