import processing.serial.*;

Serial myPort;
PImage img;

float angle = 0;
float scaleFactor = 1.0;
float imgX, imgY;
int distance = 100;

void setup() {
  size(800, 600);
  
  // قم بتغيير [0] حسب رقم المنفذ التسلسلي الخاص بالأردوينو لديك
  printArray(Serial.list());
  String portName = Serial.list()[0]; 
  myPort = new Serial(this, portName, 9600);
  myPort.bufferUntil('\n');

  // تحميل الصورة (تأكد من وجود صورة باسم image.jpg في مجلد data)
  img = loadImage("image.jpg");
  imgX = width / 2;
  imgY = height / 2;
  imageMode(CENTER);
}

void draw() {
  background(15, 15, 25);

  // التحقق من شرط اقتراب اليد (أقل من 10 سم)
  if (distance > 0 && distance <= 10) {
    // تدوير الصورة
    angle += 0.05;
    
    // عمل زوم (تكبير) بناءً على مدى القرب
    scaleFactor = map(distance, 2, 10, 2.0, 1.2); 
  } else {
    // العودة للوضع الطبيعي تدريجياً
    scaleFactor = lerp(scaleFactor, 1.0, 0.1);
  }

  // رسم وتنسيق الصورة
  pushMatrix();
  translate(imgX, imgY);
  rotate(angle);
  scale(scaleFactor);
  image(img, 0, 0, 400, 300);
  popMatrix();
  
  // عرض القراءة على الشاشة
  fill(255);
  textSize(18);
  text("Distance: " + distance + " cm", 20, 30);
}

// قراءة البيانات من الأردوينو
void serialEvent(Serial myPort) {
  String inString = myPort.readStringUntil('\n');
  if (inString != null) {
    inString = trim(inString);
    try {
      distance = int(inString);
    } catch (Exception e) {
      // تفادي أخطاء القراءة
    }
  }
}

// سحب الصورة يمين ويسار باليد/الماوس
void mouseDragged() {
  imgX += (mouseX - pmouseX);
  imgY += (mouseY - pmouseY);
}