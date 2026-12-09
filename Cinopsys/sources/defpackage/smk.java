package defpackage;

import java.util.Calendar;
import java.util.Date;

/* JADX INFO: loaded from: classes2.dex */
public final class smk extends tmk {
    public final rmk c;

    public smk(int i, glk glkVar, rmk rmkVar) {
        super(glkVar, i);
        this.c = rmkVar;
        StringBuilder sb = new StringBuilder("%");
        glkVar.g(sb);
        sb.append(true != glkVar.f() ? 't' : 'T');
        sb.append(rmkVar.q);
    }

    public static smk d(int i, glk glkVar, rmk rmkVar) {
        return new smk(i, glkVar, rmkVar);
    }

    @Override // defpackage.tmk
    public final void a(clk clkVar, Object obj) {
        char c = this.c.q;
        StringBuilder sb = clkVar.e;
        if (!(obj instanceof Date) && !(obj instanceof Calendar) && !(obj instanceof Long)) {
            StringBuilder sb2 = new StringBuilder(String.valueOf(c).length() + 2);
            sb2.append("%t");
            sb2.append(c);
            clk.b(sb, obj, sb2.toString());
            return;
        }
        StringBuilder sb3 = new StringBuilder("%");
        glk glkVar = this.b;
        glkVar.g(sb3);
        sb3.append(true != glkVar.f() ? 't' : 'T');
        sb3.append(c);
        sb.append(String.format(ilk.a, sb3.toString(), obj));
    }
}
