package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class p17 implements wa9 {
    public final /* synthetic */ long a;
    public final /* synthetic */ e4a b;

    public p17(long j, e4a e4aVar) {
        this.a = j;
        this.b = e4aVar;
    }

    @Override // defpackage.wa9
    public final xa9 b(ab9 ab9Var, List list, long j) {
        a57 a57Var;
        list.getClass();
        sa9 sa9Var = (sa9) ql2.l1(list);
        np4 np4Var = np4.q;
        if (sa9Var == null) {
            return ab9Var.a0(0, 0, np4Var, new et6((byte) 9));
        }
        lib libVarI = sa9Var.I(this.a);
        e4a e4aVar = this.b;
        a57 a57Var2 = (a57) e4aVar.getValue();
        if (a57Var2 == null || libVarI.q != ((int) (a57Var2.a >> 32)) || (a57Var = (a57) e4aVar.getValue()) == null || libVarI.t != ((int) (a57Var.a & 4294967295L))) {
            e4aVar.setValue(new a57((((long) libVarI.q) << 32) | (((long) libVarI.t) & 4294967295L)));
        }
        return ab9Var.a0(libVarI.q, libVarI.t, np4Var, new r20(libVarI, (byte) 8));
    }
}
