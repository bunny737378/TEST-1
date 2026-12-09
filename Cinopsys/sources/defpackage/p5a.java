package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class p5a implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ float t;
    public final /* synthetic */ Object u;

    public /* synthetic */ p5a(Object obj, float f, byte b) {
        this.q = b;
        this.u = obj;
        this.t = f;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        float f = this.t;
        Object obj2 = this.u;
        switch (b) {
            case 0:
                gt5 gt5Var = (gt5) obj2;
                n00 n00Var = (n00) obj;
                return new j83(((j83) gt5Var.j(n00Var)).a, ((j83) gt5Var.j(n00Var)).b, f, (auf) null);
            default:
                qgi qgiVar = (qgi) obj2;
                long jLongValue = ((Long) obj).longValue();
                boolean zH = qgiVar.h();
                d4b d4bVar = qgiVar.g;
                if (!zH) {
                    if (d4bVar.h() == Long.MIN_VALUE) {
                        d4bVar.i(jLongValue);
                        ((f4b) qgiVar.a.q).setValue(Boolean.TRUE);
                    }
                    long jH = jLongValue - d4bVar.h();
                    if (f > 0.0f && !Float.isNaN(f)) {
                        jH = ul8.S(jH / ((double) f));
                    }
                    qgiVar.o(jH);
                    qgiVar.i(jH, f <= 0.0f || Float.isNaN(f));
                }
                return woi.a;
        }
    }
}
