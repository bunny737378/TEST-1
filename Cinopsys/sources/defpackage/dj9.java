package defpackage;

import android.os.Build;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class dj9 implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ w04 t;
    public final /* synthetic */ e4a u;

    public /* synthetic */ dj9(w04 w04Var, e4a e4aVar, byte b) {
        this.q = b;
        this.t = w04Var;
        this.u = e4aVar;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        woi woiVar = woi.a;
        e4a e4aVar = this.u;
        w04 w04Var = this.t;
        switch (b) {
            case 0:
                e4aVar.setValue(new cf4(w04Var.h0((int) (((a57) obj).a & 4294967295L))));
                return woiVar;
            case 1:
                i4c i4cVar = new i4c((et5) obj, (byte) 23);
                dj9 dj9Var = new dj9(w04Var, e4aVar, (byte) 2);
                if (hh8.a()) {
                    return hh8.a() ? new eh8(i4cVar, dj9Var, Build.VERSION.SDK_INT == 28 ? kjb.a : mjb.a) : pr9.q;
                }
                throw new UnsupportedOperationException("Magnifier is only supported on API level 28 and higher.");
            default:
                ff4 ff4Var = (ff4) obj;
                e4aVar.setValue(new a57((((long) w04Var.N0(ff4.b(ff4Var.a))) << 32) | (((long) w04Var.N0(ff4.a(ff4Var.a))) & 4294967295L)));
                return woiVar;
        }
    }
}
