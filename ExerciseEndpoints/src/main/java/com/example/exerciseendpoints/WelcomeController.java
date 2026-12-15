
package com.example.exerciseendpoints;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class WelcomeController {

    @GetMapping("/name")
    public String getName() {
        return "My name is mohammed";
    }

    @GetMapping("/age")
    public String getAge() {
        return "My age is 30";
    }

    @GetMapping("/check/status")
    public String checkStatus() {
        return "Everything Ok";
    }

    @GetMapping("/health")
    public String health() {
        return "Server health is up and running";
    }

    @GetMapping("/names")
        public String[] getNames() {
            return new String [] {
                    "Mohammed", "Ali", "Yahya", "Talal"
            };
        }

    // معرفة التخصص الدراسي للطالب
    // ترجع التخصص الذي يدرسه الطالب
    @GetMapping("/student/major")
    public String getMajor() {
        return "My major is Computer Science";
    }


    // معرفة المستوى الدراسي
    // ترجع المستوى الحالي للطالب
    @GetMapping("/student/level")
    public String getLevel() {
        return "I am a third-year student";
    }


    // معرفة المعدل الجامعي
    // ترجع المعدل التراكمي للطالب
    @GetMapping("/student/gpa")
    public double getGpa() {
        return 4.5;
    }


    //  التحقق من نجاح الطالب
    // إذا كان المعدل 3 أو أكثر يعتبر الطالب ناجحاً
    @GetMapping("/student/pass")
    public String checkPass() {
        double gpa = 4.5;

        if (gpa >= 3.0) {
            return "Student passed successfully";
        } else {
            return "Student failed";
        }
    }


    // التحقق من أهلية الطالب للتخرج
    // الطالب يحتاج إلى 120 ساعة دراسية للتخرج
    @GetMapping("/student/graduation")
    public String checkGraduation() {
        int completedHours = 100;

        if (completedHours >= 120) {
            return "Student is eligible for graduation";
        } else {
            return "Student needs more credit hours";
        }
    }


    // حساب الساعات المتبقية للتخرج
    // تحسب عدد الساعات التي يحتاجها الطالب
    @GetMapping("/student/remaining-hours")
    public int getRemainingHours() {
        int requiredHours = 120;
        int completedHours = 100;

        return requiredHours - completedHours;
    }


    // تحديد حالة الطالب
    // إذا كان الطالب يدرس يعتبر Active
    @GetMapping("/student/status")
    public String getStudentStatus() {
        boolean isEnrolled = true;

        if (isEnrolled) {
            return "Student is Active";
        } else {
            return "Student is Inactive";
        }
    }
    }

