package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class xnc implements et5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ qnc t;
    public final /* synthetic */ snc u;

    public /* synthetic */ xnc(qnc qncVar, snc sncVar, byte b) {
        this.q = b;
        this.t = qncVar;
        this.u = sncVar;
    }

    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4, types: [ja3, lc3, yb3] */
    /* JADX WARN: Type inference failed for: r0v6 */
    @Override // defpackage.et5
    public final Object b() {
        int i;
        ?? r0;
        byte b = this.q;
        qnc qncVar = this.t;
        woi woiVar = woi.a;
        snc sncVar = this.u;
        switch (b) {
            case 0:
                vbb.m0(qncVar, sncVar);
                break;
            case 1:
                qnc qncVar2 = this.t;
                qncVar2.getClass();
                sncVar.getClass();
                String str = sncVar.c;
                String str2 = sncVar.d;
                qncVar2.y.add(sncVar.l() + "_" + sncVar.c());
                boolean zF = sncVar.F();
                String str3 = sncVar.a;
                if (zF) {
                    if (str2 != null) {
                        str = str2;
                    }
                    Integer num = sncVar.e;
                    Integer num2 = sncVar.q;
                    String str4 = sncVar.r;
                    Integer num3 = sncVar.g;
                    Double d = sncVar.f;
                    String str5 = sncVar.I;
                    str3.getClass();
                    str.getClass();
                    i = 3;
                    String str6 = str;
                    r0 = 0;
                    i53.A(e9e.r(qncVar2), null, null, new fo9(qncVar2, str3, str6, num, num2, str4, num3, d, str5, null), 3);
                } else {
                    i = 3;
                    String str7 = str2 == null ? str : str2;
                    Integer num4 = sncVar.e;
                    String str8 = sncVar.I;
                    Integer num5 = sncVar.n;
                    Integer num6 = sncVar.q;
                    String str9 = sncVar.r;
                    Integer num7 = sncVar.g;
                    Double d2 = sncVar.f;
                    boolean z = sncVar.p;
                    str3.getClass();
                    str7.getClass();
                    r0 = 0;
                    i53.A(e9e.r(qncVar2), null, null, new anc(qncVar2, str3, str7, num4, str8, num5, num6, str9, num7, d2, z, null), 3);
                }
                i53.A(e9e.r(qncVar2), r0, r0, new lbc((byte) 5, (ja3) r0, sncVar, qncVar2), i);
                break;
            default:
                vbb.m0(qncVar, sncVar);
                break;
        }
        return woiVar;
    }
}
