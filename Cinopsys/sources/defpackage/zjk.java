package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class zjk implements Runnable {
    public final /* synthetic */ byte q;
    public final /* synthetic */ String t;
    public final /* synthetic */ long u;
    public final /* synthetic */ qwk v;

    public /* synthetic */ zjk(qwk qwkVar, String str, long j, byte b) {
        this.q = b;
        this.t = str;
        this.u = j;
        this.v = qwkVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.q;
        long j = this.u;
        String str = this.t;
        qwk qwkVar = this.v;
        switch (b) {
            case 0:
                qwkVar.P();
                ual.m(str);
                ve0 ve0Var = qwkVar.u;
                if (ve0Var.isEmpty()) {
                    qwkVar.v = j;
                }
                Integer num = (Integer) ve0Var.get(str);
                if (num != null) {
                    ve0Var.put(str, Integer.valueOf(num.intValue() + 1));
                } else if (ve0Var.u < 100) {
                    ve0Var.put(str, 1);
                    qwkVar.t.put(str, Long.valueOf(j));
                } else {
                    k2l k2lVar = ((f4l) qwkVar.q).x;
                    f4l.m(k2lVar);
                    k2lVar.A.a("Too many ads visible");
                }
                break;
            default:
                qwkVar.P();
                ual.m(str);
                ve0 ve0Var2 = qwkVar.u;
                Integer num2 = (Integer) ve0Var2.get(str);
                f4l f4lVar = (f4l) qwkVar.q;
                if (num2 == null) {
                    k2l k2lVar2 = f4lVar.x;
                    f4l.m(k2lVar2);
                    k2lVar2.x.b("Call to endAdUnitExposure for unknown ad unit id", str);
                } else {
                    i1l i1lVar = f4lVar.D;
                    k2l k2lVar3 = f4lVar.x;
                    f4l.l(i1lVar);
                    v0l v0lVarG0 = i1lVar.g0(false);
                    int iIntValue = num2.intValue() - 1;
                    if (iIntValue != 0) {
                        ve0Var2.put(str, Integer.valueOf(iIntValue));
                    } else {
                        ve0Var2.remove(str);
                        ve0 ve0Var3 = qwkVar.t;
                        Long l = (Long) ve0Var3.get(str);
                        if (l == null) {
                            f4l.m(k2lVar3);
                            k2lVar3.x.a("First ad unit exposure time was never set");
                        } else {
                            long jLongValue = j - l.longValue();
                            ve0Var3.remove(str);
                            qwkVar.e0(str, jLongValue, v0lVarG0);
                        }
                        if (ve0Var2.isEmpty()) {
                            long j2 = qwkVar.v;
                            if (j2 != 0) {
                                qwkVar.d0(j - j2, v0lVarG0);
                                qwkVar.v = 0L;
                            } else {
                                f4l.m(k2lVar3);
                                k2lVar3.x.a("First ad exposure time was never set");
                            }
                        }
                    }
                }
                break;
        }
    }
}
