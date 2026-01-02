
package src.Components;

import javax.swing.*;
import java.awt.event.ActionListener;

public class Button {
    public JButton newButton;

    public Button(String txt) {
        newButton = new JButton(txt);
        newButton.setBounds(150, 100, 100, 30);
    }

    public void addActionListener(ActionListener listener) {
        newButton.addActionListener(listener);
    }
}


// תשלח הודעה לגל הרכזת לגבי החיסורים בקורס ״ארכיטקטורת מחשב ומערכות הפעלה״ ותנסח לה מייל שמסביר שהייתי נוכח בשיעורים הללו פרט לשיעור בתאריך 28.12 עקב 'מחלה שאגיש לגביו אישור מחלה בהמשך

// תציין גם שראיתי את ההודעה של המרצה בקורס ג׳ון שאומר שהחיסורים הללו יתבטלו עד סוף הסמטמר, אצל חלק מהסטודנטים החיסורים כבר יתבטלו אבל אצלי הם עדין לא התבטלו ותבקש ממנה שתשים לזה לא שלא יורידו לי בציון שלא לצורך

// מצרף כאן רפרנס להודעה על החיסורים מאת המרצה ג׳ון
// To all those who have written to me about attendance:

// As I have said in class several times, there are some problems with the system for recording attendance in Moodle. Don't worry, I will try to correct all the attendance records before the end of the semester.