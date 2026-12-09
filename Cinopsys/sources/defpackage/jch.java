package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class jch implements jd4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bch b;
    public final /* synthetic */ ech c;
    public final /* synthetic */ Object d;

    public /* synthetic */ jch(bch bchVar, ech echVar, Object obj, byte b) {
        this.a = b;
        this.b = bchVar;
        this.c = echVar;
        this.d = obj;
    }

    @Override // defpackage.jd4
    public final void a() {
        switch (this.a) {
            case 0:
                this.b.a(this.c, tp4.q, this.d);
                break;
            default:
                bch bchVar = this.b;
                ech echVar = this.c;
                Object obj = this.d;
                obj.getClass();
                ArrayList arrayListD1 = ql2.d1(bchVar.j, new k3b(echVar, obj));
                boolean zI = e77.i(ql2.T0(arrayListD1), ql2.T0(bchVar.j));
                bchVar.j = arrayListD1;
                if (!zI) {
                    bchVar.c();
                }
                break;
        }
    }
}
