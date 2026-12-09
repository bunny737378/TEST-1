package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class dcl extends RuntimeException {
    public final int q;

    public dcl(int i, String str, h60 h60Var) {
        String strValueOf;
        if (str != null) {
            StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 2 + str.length());
            sb.append(i);
            sb.append(": ");
            sb.append(str);
            strValueOf = sb.toString();
        } else {
            strValueOf = String.valueOf(i);
        }
        super(strValueOf, h60Var);
        this.q = i;
    }
}
