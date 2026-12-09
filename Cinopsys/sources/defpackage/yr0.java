package defpackage;

import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes3.dex */
public final class yr0 implements q17 {
    public static final Pattern a = Pattern.compile("^[a-zA-Z][a-zA-Z0-9.+-]{1,31}:[^<>\u0000- ]*$");
    public static final Pattern b = Pattern.compile("^([a-zA-Z0-9.!#$%&'*+/=?^_`{|}~-]+@[a-zA-Z0-9](?:[a-zA-Z0-9-]{0,61}[a-zA-Z0-9])?(?:\\.[a-zA-Z0-9](?:[a-zA-Z0-9-]{0,61}[a-zA-Z0-9])?)*)$");

    @Override // defpackage.q17
    public final oj8 a(v17 v17Var) {
        String strConcat;
        bod bodVar = v17Var.h;
        bodVar.g();
        wpc wpcVarK = bodVar.k();
        if (bodVar.b('>') > 0) {
            vc0 vc0VarC = bodVar.c(wpcVarK, bodVar.k());
            String strD = vc0VarC.d();
            bodVar.g();
            if (a.matcher(strD).matches()) {
                strConcat = strD;
            } else {
                strConcat = b.matcher(strD).matches() ? "mailto:".concat(strD) : null;
            }
            if (strConcat != null) {
                mv7 mv7Var = new mv7(strConcat, null);
                wyg wygVar = new wyg(strD);
                wygVar.g(vc0VarC.e());
                mv7Var.c(wygVar);
                return new oj8(mv7Var, bodVar.k(), (byte) 21);
            }
        }
        return null;
    }
}
