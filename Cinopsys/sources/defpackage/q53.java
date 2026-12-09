package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class q53 implements pca {
    public final String a;

    public q53(String str) {
        str.getClass();
        this.a = str;
    }

    @Override // defpackage.np5
    public final c23 a() {
        this.a.getClass();
        return new c23();
    }

    @Override // defpackage.np5
    public final v4b b() {
        List listN;
        String strSubstring;
        String strSubstring2 = this.a;
        int length = strSubstring2.length();
        mp4 mp4Var = mp4.q;
        if (length == 0) {
            listN = mp4Var;
        } else {
            pw7 pw7VarW = bn1.w();
            String strSubstring3 = "";
            if (qsh.t(strSubstring2.charAt(0))) {
                int length2 = strSubstring2.length();
                int i = 0;
                while (true) {
                    if (i >= length2) {
                        strSubstring = strSubstring2;
                        break;
                    }
                    if (!qsh.t(strSubstring2.charAt(i))) {
                        strSubstring = strSubstring2.substring(0, i);
                        break;
                    }
                    i++;
                }
                pw7VarW.add(new lka(bn1.N(new r53(strSubstring))));
                int length3 = strSubstring2.length();
                int i2 = 0;
                while (true) {
                    if (i2 >= length3) {
                        strSubstring2 = "";
                        break;
                    }
                    if (!qsh.t(strSubstring2.charAt(i2))) {
                        strSubstring2 = strSubstring2.substring(i2);
                        break;
                    }
                    i2++;
                }
            }
            if (strSubstring2.length() > 0) {
                if (qsh.t(strSubstring2.charAt(strSubstring2.length() - 1))) {
                    int length4 = strSubstring2.length();
                    while (true) {
                        length4--;
                        if (-1 >= length4) {
                            break;
                        }
                        if (!qsh.t(strSubstring2.charAt(length4))) {
                            strSubstring3 = strSubstring2.substring(0, length4 + 1);
                            break;
                        }
                    }
                    pw7VarW.add(new xib(strSubstring3));
                    for (int length5 = strSubstring2.length() - 1; -1 < length5; length5--) {
                        if (!qsh.t(strSubstring2.charAt(length5))) {
                            strSubstring2 = strSubstring2.substring(length5 + 1);
                            break;
                        }
                    }
                    pw7VarW.add(new lka(bn1.N(new r53(strSubstring2))));
                } else {
                    pw7VarW.add(new xib(strSubstring2));
                }
            }
            listN = bn1.n(pw7VarW);
        }
        return new v4b(listN, mp4Var);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof q53) {
            return e77.i(this.a, ((q53) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return tb2.p(new StringBuilder("ConstantFormatStructure("), this.a, ')');
    }
}
