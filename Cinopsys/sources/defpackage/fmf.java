package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public abstract class fmf {
    public static final z1d a = new z1d("(?:(\\d+)h)?\\s*(?:(\\d+)m)?");

    public static Integer a(String str) {
        if (str == null || xcg.X0(str)) {
            return null;
        }
        ol8 ol8VarD = a.d(xcg.y1(str).toString());
        if (ol8VarD == null) {
            return null;
        }
        Integer numH0 = edg.H0((String) ((ml8) ol8VarD.a()).get(1));
        int iIntValue = numH0 != null ? numH0.intValue() : 0;
        Integer numH1 = edg.H0((String) ((ml8) ol8VarD.a()).get(2));
        int iIntValue2 = (iIntValue * 60) + (numH1 != null ? numH1.intValue() : 0);
        if (iIntValue2 > 0) {
            return Integer.valueOf(iIntValue2);
        }
        return null;
    }

    public static Integer b(Integer num) {
        if (num == null || num.intValue() <= 0) {
            return null;
        }
        return num;
    }
}
