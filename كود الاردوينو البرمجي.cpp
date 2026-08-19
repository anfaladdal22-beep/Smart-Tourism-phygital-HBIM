// دبابيس حساس ألتراسونيك HC-SR04
const int trigPin = 9;
const int echoPin = 10;

long duration;
int distance;

void setup() {
  pinMode(trigPin, OUTPUT);
  pinMode(echoPin, INPUT);
  Serial.begin(9600); // بدء الاتصال التسلسلي
}

void loop() {
  // إرسال نبضة الحساس
  digitalWrite(trigPin, LOW);
  delayMicroseconds(2);
  digitalWrite(trigPin, HIGH);
  delayMicroseconds(10);
  digitalWrite(trigPin, LOW);

  // حساب وقت العودة والمسافة بالسنتيمتر
  duration = pulseIn(echoPin, HIGH);
  distance = duration * 0.034 / 2;

  // إرسال المسافة عبر Serial
  Serial.println(distance);

  delay(100); // تحديث كل 100 ميلي ثانية
}