package defpackage;

import android.content.Context;
import android.os.Parcel;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class b0l implements wnk, c3d, vfg, ka3 {
    public final /* synthetic */ byte q;
    public final Object t;

    public b0l(ij2 ij2Var) {
        this.q = (byte) 0;
        this.t = ij2Var;
        ij2Var.d = this;
    }

    @Override // defpackage.wnk
    public final Object a() {
        byte b = this.q;
        Object obj = this.t;
        switch (b) {
            case 1:
                Context context = ((lo4) obj).q;
                if (context != null) {
                    return context;
                }
                vbd.s("Cannot return null from a non-@Nullable @Provides method");
                return null;
            default:
                Context context2 = ((lo4) ((b0l) obj).t).q;
                if (context2 != null) {
                    return new wel(context2);
                }
                vbd.s("Cannot return null from a non-@Nullable @Provides method");
                return null;
        }
    }

    @Override // defpackage.c3d
    public final void accept(Object obj, Object obj2) {
        int i = y9l.k;
        x9l x9lVar = new x9l((jyg) obj2);
        bal balVar = (bal) ((cal) obj).u();
        byte[] bArrA = ((ubl) this.t).a();
        Parcel parcelG = balVar.g();
        stk.c(parcelG, x9lVar);
        parcelG.writeByteArray(bArrA);
        balVar.H(parcelG, 31);
    }

    public final adl b(String str, boolean z) {
        return new adl(str, (u93) this.t, z);
    }

    public final void c(int i, Object obj, x3l x3lVar) throws kj2 {
        ij2 ij2Var = (ij2) this.t;
        dzk dzkVar = (dzk) obj;
        ij2Var.z(i, 2);
        ij2Var.B(dzkVar.c(x3lVar));
        x3lVar.h(dzkVar, this);
    }

    @Override // defpackage.vfg
    public final Object get() {
        return new fqb(new iel((vfg) ((v70) this.t).t));
    }

    @Override // defpackage.ka3
    public final /* bridge */ /* synthetic */ Object h(nfl nflVar) {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll((List) this.t);
        return leg.l0(arrayList);
    }

    public /* synthetic */ b0l(Object obj, byte b) {
        this.q = b;
        this.t = obj;
    }
}
