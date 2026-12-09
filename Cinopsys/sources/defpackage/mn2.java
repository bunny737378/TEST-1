package defpackage;

import android.graphics.Color;

/* JADX INFO: loaded from: classes3.dex */
public abstract class mn2 {
    public static final z1d a = new z1d("^#([A-Fa-f0-9]{2})([A-Fa-f0-9]{2})([A-Fa-f0-9]{2})([A-Fa-f0-9]{2})?$");

    public static final int a(String str) {
        str.getClass();
        ol8 ol8VarD = a.d(str);
        if (ol8VarD == null) {
            return Color.parseColor(str);
        }
        String str2 = (String) ((ml8) ol8VarD.a()).get(1);
        String str3 = (String) ((ml8) ol8VarD.a()).get(2);
        String str4 = (String) ((ml8) ol8VarD.a()).get(3);
        Object objN0 = ql2.N0(4, ol8VarD.a());
        String str5 = (String) objN0;
        if (str5 == null || xcg.X0(str5)) {
            objN0 = null;
        }
        String str6 = (String) objN0;
        if (str6 == null) {
            str6 = "FF";
        }
        jn4.y(16);
        int i = Integer.parseInt(str6, 16);
        jn4.y(16);
        int i2 = Integer.parseInt(str2, 16);
        jn4.y(16);
        int i3 = Integer.parseInt(str3, 16);
        jn4.y(16);
        return (i << 24) | (i2 << 16) | (i3 << 8) | Integer.parseInt(str4, 16);
    }
}
