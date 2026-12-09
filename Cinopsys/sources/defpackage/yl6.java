package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class yl6 implements q17 {
    public static final vjk a;
    public static final vjk b;
    public static final vjk c;
    public static final vjk d;
    public static final vjk e;
    public static final vjk f;

    static {
        ztk ztkVarP = vjk.p();
        ztkVarP.E('A', 'Z');
        ztkVarP.E('a', 'z');
        vjk vjkVar = new vjk(ztkVarP);
        a = vjkVar;
        b = vjkVar;
        ztk ztkVarZ = vjkVar.z();
        ztkVarZ.E('0', '9');
        ztkVarZ.q('-');
        c = new vjk(ztkVarZ);
        ztk ztkVarZ2 = vjkVar.z();
        ztkVarZ2.q('_');
        ztkVarZ2.q(':');
        vjk vjkVar2 = new vjk(ztkVarZ2);
        d = vjkVar2;
        ztk ztkVarZ3 = vjkVar2.z();
        ztkVarZ3.E('0', '9');
        ztkVarZ3.q('.');
        ztkVarZ3.q('-');
        e = new vjk(ztkVarZ3);
        ztk ztkVarP2 = vjk.p();
        ztkVarP2.q(' ');
        ztkVarP2.q('\t');
        ztkVarP2.q('\n');
        ztkVarP2.q((char) 11);
        ztkVarP2.q('\f');
        ztkVarP2.q('\r');
        ztkVarP2.q('\"');
        ztkVarP2.q('\'');
        ztkVarP2.q('=');
        ztkVarP2.q('<');
        ztkVarP2.q('>');
        ztkVarP2.q('`');
        f = new vjk(ztkVarP2);
    }

    public static oj8 b(wpc wpcVar, bod bodVar) {
        String strD = bodVar.c(wpcVar, bodVar.k()).d();
        xl6 xl6Var = new xl6();
        xl6Var.g = strD;
        return new oj8(xl6Var, bodVar.k(), (byte) 21);
    }

    /* JADX WARN: Code duplicated, block: B:109:0x008d A[EDGE_INSN: B:109:0x008d->B:32:0x008d BREAK  A[LOOP:1: B:27:0x0079->B:37:0x0099], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:30:0x0081  */
    /* JADX WARN: Code duplicated, block: B:35:0x0095  */
    /* JADX WARN: Code duplicated, block: B:37:0x0099 A[LOOP:1: B:27:0x0079->B:37:0x0099, LOOP_END] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x0093 -> B:36:0x0097). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.q17
    public final defpackage.oj8 a(defpackage.v17 r9) {
        /*
            Method dump skipped, instruction units count: 366
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yl6.a(v17):oj8");
    }
}
