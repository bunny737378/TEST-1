package defpackage;

import android.graphics.Bitmap;
import com.cinopsys.movieshows.MainActivity;

/* JADX INFO: loaded from: classes2.dex */
public final class yh8 implements sg5 {
    public final /* synthetic */ MainActivity q;
    public final /* synthetic */ yz t;
    public final /* synthetic */ u97[] u;
    public final /* synthetic */ hc3 v;
    public final /* synthetic */ e4a w;
    public final /* synthetic */ e4a x;

    public yh8(MainActivity mainActivity, yz yzVar, u97[] u97VarArr, hc3 hc3Var, e4a e4aVar, e4a e4aVar2) {
        this.q = mainActivity;
        this.t = yzVar;
        this.u = u97VarArr;
        this.v = hc3Var;
        this.w = e4aVar;
        this.x = e4aVar2;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.sg5
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final Object m(bkg bkgVar, ja3 ja3Var) {
        xh8 xh8Var;
        yz yzVar;
        bkg bkgVar2;
        u97[] u97VarArr;
        hc3 hc3Var;
        e4a e4aVar;
        Bitmap bitmap;
        if (ja3Var instanceof xh8) {
            xh8Var = (xh8) ja3Var;
            int i = xh8Var.D;
            if ((i & Integer.MIN_VALUE) != 0) {
                xh8Var.D = i - Integer.MIN_VALUE;
            } else {
                xh8Var = new xh8(this, ja3Var);
            }
        } else {
            xh8Var = new xh8(this, ja3Var);
        }
        Object objQ = xh8Var.B;
        int i2 = xh8Var.D;
        ja3 ja3Var2 = null;
        jc3 jc3Var = jc3.q;
        if (i2 == 0) {
            d26.N(objQ);
            xh8Var.v = bkgVar;
            xh8Var.D = 1;
            int i3 = MainActivity.M0;
            objQ = this.q.q(xh8Var);
            if (objQ != jc3Var) {
            }
            return jc3Var;
        }
        if (i2 == 1) {
            bkgVar = xh8Var.v;
            d26.N(objQ);
        } else {
            if (i2 != 2) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            bitmap = xh8Var.A;
            e4aVar = xh8Var.z;
            hc3Var = xh8Var.y;
            u97VarArr = (u97[]) xh8Var.x;
            yzVar = xh8Var.w;
            bkgVar2 = xh8Var.v;
            d26.N(objQ);
        }
        hv hvVar = new hv(bitmap);
        int i4 = MainActivity.M0;
        e4aVar.setValue(hvVar);
        u97VarArr[0] = i53.A(hc3Var, null, null, new om1(yzVar, ja3Var2, (byte) 10), 3);
        bkgVar = bkgVar2;
        sv2 sv2Var = bkgVar.b;
        woi woiVar = woi.a;
        sv2Var.g0(woiVar);
        return woiVar;
        Bitmap bitmap2 = (Bitmap) objQ;
        if (bitmap2 != null) {
            boolean z = bkgVar.a;
            int i5 = MainActivity.M0;
            this.w.setValue(Boolean.valueOf(z));
            Float f = new Float(0.0f);
            xh8Var.v = bkgVar;
            yzVar = this.t;
            xh8Var.w = yzVar;
            u97[] u97VarArr2 = this.u;
            xh8Var.x = u97VarArr2;
            hc3 hc3Var2 = this.v;
            xh8Var.y = hc3Var2;
            e4a e4aVar2 = this.x;
            xh8Var.z = e4aVar2;
            xh8Var.A = bitmap2;
            xh8Var.D = 2;
            if (yzVar.f(xh8Var, f) != jc3Var) {
                bkgVar2 = bkgVar;
                u97VarArr = u97VarArr2;
                hc3Var = hc3Var2;
                e4aVar = e4aVar2;
                bitmap = bitmap2;
                hv hvVar2 = new hv(bitmap);
                int i6 = MainActivity.M0;
                e4aVar.setValue(hvVar2);
                u97VarArr[0] = i53.A(hc3Var, null, null, new om1(yzVar, ja3Var2, (byte) 10), 3);
                bkgVar = bkgVar2;
            }
            return jc3Var;
        }
        sv2 sv2Var2 = bkgVar.b;
        woi woiVar2 = woi.a;
        sv2Var2.g0(woiVar2);
        return woiVar2;
    }
}
