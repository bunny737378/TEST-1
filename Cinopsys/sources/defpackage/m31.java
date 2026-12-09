package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class m31 implements q17 {
    @Override // defpackage.q17
    public final oj8 a(v17 v17Var) {
        bod bodVar = v17Var.h;
        wpc wpcVarK = bodVar.k();
        int iF = bodVar.f('`');
        wpc wpcVarK2 = bodVar.k();
        while (bodVar.b('`') > 0) {
            wpc wpcVarK3 = bodVar.k();
            if (bodVar.f('`') == iF) {
                xi2 xi2Var = new xi2();
                String strReplace = bodVar.c(wpcVarK2, wpcVarK3).d().replace('\n', ' ');
                if (strReplace.length() >= 3) {
                    int i = 0;
                    if (strReplace.charAt(0) == ' ' && strReplace.charAt(strReplace.length() - 1) == ' ') {
                        int length = strReplace.length();
                        while (true) {
                            if (i >= length) {
                                i = length;
                                break;
                            }
                            if (strReplace.charAt(i) != ' ') {
                                break;
                            }
                            i++;
                        }
                        if (i != length) {
                            strReplace = strReplace.substring(1, strReplace.length() - 1);
                        }
                    }
                }
                xi2Var.g = strReplace;
                return new oj8(xi2Var, bodVar.k(), (byte) 21);
            }
        }
        return new oj8(new wyg(bodVar.c(wpcVarK, wpcVarK2).d()), wpcVarK2, (byte) 21);
    }
}
