package defpackage;

import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes3.dex */
public final class l31 implements q17 {
    public static final Pattern a = Pattern.compile("^[!\"#$%&'()*+,./:;<=>?@\\[\\\\\\]^_`{|}~-]");

    @Override // defpackage.q17
    public final oj8 a(v17 v17Var) {
        bod bodVar = v17Var.h;
        bodVar.g();
        char cJ = bodVar.j();
        if (cJ == '\n') {
            bodVar.g();
            return new oj8(new n76(), bodVar.k(), (byte) 21);
        }
        if (!a.matcher(String.valueOf(cJ)).matches()) {
            return new oj8(new wyg("\\"), bodVar.k(), (byte) 21);
        }
        bodVar.g();
        return new oj8(new wyg(String.valueOf(cJ)), bodVar.k(), (byte) 21);
    }
}
