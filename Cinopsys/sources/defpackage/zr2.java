package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zr2 {
    public static final z1d a = new z1d("\\s+");
    public static final z1d b = new z1d("\\[/?spoiler]", a2d.t);

    public static final boolean a(int i, String str) {
        int i2;
        str.getClass();
        List<String> listH = a.h(b.g(str, " "));
        if (listH.isEmpty()) {
            i2 = 0;
        } else {
            i2 = 0;
            for (String str2 : listH) {
                for (int i3 = 0; i3 < str2.length(); i3++) {
                    if (Character.isLetter(str2.charAt(i3))) {
                        i2++;
                        if (i2 >= 0) {
                            break;
                        }
                        bn1.a0();
                        throw null;
                    }
                }
            }
        }
        return i2 >= i;
    }
}
