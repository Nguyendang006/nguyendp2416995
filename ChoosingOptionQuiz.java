import javax.swing.JOptionPane;

public class ChoosingOptionQuiz {
    public static void main(String[] args) {

        String[] option = {"I do", "I don't"};

        int lua_chon = JOptionPane.showOptionDialog(
                null,
                "Do you want to change to the first class ticket?",
                "Confirm",
                JOptionPane.DEFAULT_OPTION,
                JOptionPane.INFORMATION_MESSAGE,
                null,
                option,
                option[1]
        );

        JOptionPane.showMessageDialog(null, "You've chosen: " +  (lua_chon == 0 ? "Agree" : "Disagree"));

        System.exit(0);
    }
}
// Nếu như người dùng chọn cancel thì cái thông báo sẽ hiện You choose option NO
