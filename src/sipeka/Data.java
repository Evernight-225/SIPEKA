/**
 * DATABASE KHUSUS AKUN
 * 
 * penjelasan
 * get(0)[0] dan get(0)[1]
 * get(0)= urutan akun
 * [0]= nama akun
 * [1]= password akun
 */

package sipeka;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Data {

    // Index [0] = username, [1] = password
    private static final ArrayList<String[]> Akun = new ArrayList<>();
    private static String userOn = null; //user yang sedang aktif

    static {
        Akun.add(new String[]{"admin", "1234"}); //akun default
    }

    private Data() {
    }

    public static boolean AkunAdd(String username, String password) {
        if (username == null || username.isBlank() || password == null || password.length() < 4) {
            return false;
        }
        String user = username;
        if (AkunSave(user) != null) {
            return false;
        }
        Akun.add(new String[]{user, password});
        return true;
    }

    public static String[] AkunSave(String username) {
        if (username == null) {
            return null;
        }
        for (String[] CekAkun : Akun) {
            if (CekAkun[0].equalsIgnoreCase(username)) {
                return CekAkun;
            }
        }
        return null;
    }

    public static boolean Login(String username, String password) {
        String[] CurrentAkun = AkunSave(username);
        if (CurrentAkun != null && CurrentAkun[1].equals(password)) {
            userOn = CurrentAkun[0];
            return true;
        }
        return false;
    }

    public static void logout() { //logout
        userOn = null;
    }

    public static String getUserAktif() {
        return userOn;
    }

    public static List<String[]> getDaftarAkun() {
        return Collections.unmodifiableList(Akun);
    }
}