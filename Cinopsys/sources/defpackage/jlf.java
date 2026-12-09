package defpackage;

import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public abstract class jlf {
    public static final z1d a = new z1d("^https://(?:[a-z0-9-]+\\.)*simkl\\.com/(movies|tv|anime)/(\\d+)", a2d.t);

    public static zlf a(String str) {
        ol8 ol8VarA;
        if (str == null || (ol8VarA = a.a(0, str)) == null) {
            return null;
        }
        String str2 = (String) ((ml8) ol8VarA.a()).get(1);
        String str3 = (String) ((ml8) ol8VarA.a()).get(2);
        String lowerCase = str2.toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        return new zlf(str3, lowerCase.equals("anime"), lowerCase.equals("movies"));
    }
}
