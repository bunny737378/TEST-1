package defpackage;

import android.content.ContentResolver;
import android.content.Context;
import android.net.Uri;
import android.os.Looper;
import android.provider.Settings;

/* JADX INFO: loaded from: classes.dex */
public final class at9 implements zs9 {
    public final Context q;
    public da3 t;
    public final b4b u = new b4b(1.0f);
    public p4g v;

    public at9(Context context) {
        this.q = context;
    }

    @Override // defpackage.yb3
    public final Object B(ut5 ut5Var, Object obj) {
        return ut5Var.p(obj, this);
    }

    @Override // defpackage.yb3
    public final yb3 E(xb3 xb3Var) {
        return i53.D(this, xb3Var);
    }

    @Override // defpackage.zs9
    public final float G() {
        ja3 ja3Var;
        l5g l5gVar;
        if (this.v == null) {
            Context context = this.q;
            y3a y3aVar = ebk.a;
            synchronized (y3aVar) {
                Object objG = y3aVar.g(context);
                ja3Var = null;
                if (objG == null) {
                    ContentResolver contentResolver = context.getContentResolver();
                    Uri uriFor = Settings.Global.getUriFor("animator_duration_scale");
                    rp1 rp1VarD = rn3.d(-1, 6, null);
                    ba0 ba0Var = new ba0(new zn3(contentResolver, uriFor, new dbk(rp1VarD, bn1.v(Looper.getMainLooper())), rp1VarD, context, null), (byte) 11);
                    ufg ufgVarQ = jn4.q();
                    ay3 ay3Var = xc4.a;
                    objG = rn3.W(ba0Var, new da3(i53.G(ufgVarQ, ji8.a)), new a5g(0L), Float.valueOf(Settings.Global.getFloat(context.getContentResolver(), "animator_duration_scale", 1.0f)));
                    y3aVar.m(context, objG);
                }
                l5gVar = (l5g) objG;
            }
            this.u.i(((Number) l5gVar.getValue()).floatValue());
            da3 da3Var = this.t;
            if (da3Var == null) {
                ds.r("MotionDurationScale scale factor requested before recomposer loop start");
                return 0.0f;
            }
            this.v = i53.A(da3Var, null, null, new vt((byte) 14, ja3Var, (Object) l5gVar, (Object) this), 3);
        }
        return this.u.h();
    }

    @Override // defpackage.yb3
    public final yb3 O(yb3 yb3Var) {
        return i53.G(this, yb3Var);
    }

    @Override // defpackage.yb3
    public final wb3 R(xb3 xb3Var) {
        return i53.u(this, xb3Var);
    }
}
