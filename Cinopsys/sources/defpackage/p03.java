package defpackage;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.os.CancellationSignal;
import android.view.ScrollCaptureCallback;
import android.view.ScrollCaptureSession;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes2.dex */
public final class p03 implements ScrollCaptureCallback {
    public final d8e a;
    public final w47 b;
    public final upd c;
    public final gt d;
    public final da3 e;
    public final zk6 f;

    public p03(d8e d8eVar, w47 w47Var, da3 da3Var, upd updVar, gt gtVar) {
        this.a = d8eVar;
        this.b = w47Var;
        this.c = updVar;
        this.d = gtVar;
        this.e = new da3(da3Var.q.O(c84.t));
        this.f = new zk6(w47Var.b(), new o03(this, null));
    }

    /* JADX WARN: Code duplicated, block: B:32:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:34:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(ScrollCaptureSession scrollCaptureSession, w47 w47Var, la3 la3Var) {
        n03 n03Var;
        int i;
        int i2;
        ScrollCaptureSession scrollCaptureSession2;
        int i3;
        w47 w47Var2;
        int i4;
        int iU;
        int iU2;
        int i5;
        int i6;
        Canvas canvasLockHardwareCanvas;
        if (la3Var instanceof n03) {
            n03Var = (n03) la3Var;
            int i7 = n03Var.B;
            if ((i7 & Integer.MIN_VALUE) != 0) {
                n03Var.B = i7 - Integer.MIN_VALUE;
            } else {
                n03Var = new n03(this, la3Var);
            }
        } else {
            n03Var = new n03(this, la3Var);
        }
        Object obj = n03Var.z;
        int i8 = n03Var.B;
        zk6 zk6Var = this.f;
        jc3 jc3Var = jc3.q;
        if (i8 == 0) {
            d26.N(obj);
            i = w47Var.b;
            i2 = w47Var.d;
            n03Var.v = scrollCaptureSession;
            n03Var.w = w47Var;
            n03Var.x = i;
            n03Var.y = i2;
            n03Var.B = 1;
            if (i > i2) {
                zk6Var.getClass();
                w46.d(i, i2, " ≤ max=", "Expected min=");
                return null;
            }
            int i9 = i2 - i;
            int i10 = zk6Var.a;
            if (i9 > i10) {
                ds.g(bjb.i(i9, i10, "Expected range (", ") to be ≤ viewportSize="));
                return null;
            }
            Object objB = zk6Var.b((((i9 / 2) + i) - (i10 / 2)) - zk6Var.b, n03Var);
            Object obj2 = woi.a;
            if (objB != jc3Var) {
                objB = obj2;
            }
            if (objB == jc3Var) {
                obj2 = objB;
            }
            if (obj2 != jc3Var) {
            }
            return jc3Var;
        }
        if (i8 == 1) {
            int i11 = n03Var.y;
            int i12 = n03Var.x;
            w47 w47Var3 = n03Var.w;
            ScrollCaptureSession scrollCaptureSession3 = (ScrollCaptureSession) n03Var.v;
            d26.N(obj);
            i = i12;
            w47Var = w47Var3;
            i2 = i11;
            scrollCaptureSession = scrollCaptureSession3;
        } else {
            if (i8 != 2) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i3 = n03Var.y;
            i4 = n03Var.x;
            w47Var2 = n03Var.w;
            scrollCaptureSession2 = (ScrollCaptureSession) n03Var.v;
            d26.N(obj);
        }
        iU = zsk.u(i4 - ul8.R(zk6Var.b), 0, zk6Var.a);
        iU2 = zsk.u(i3 - ul8.R(zk6Var.b), 0, zk6Var.a);
        i5 = w47Var2.a;
        i6 = w47Var2.c;
        if (iU == iU2) {
            return w47.e;
        }
        canvasLockHardwareCanvas = scrollCaptureSession2.getSurface().lockHardwareCanvas();
        try {
            canvasLockHardwareCanvas.save();
            canvasLockHardwareCanvas.translate(-i5, -iU);
            w47 w47Var4 = this.b;
            canvasLockHardwareCanvas.translate(-w47Var4.a, -w47Var4.b);
            this.d.getRootView().draw(canvasLockHardwareCanvas);
            int iR = ul8.R(zk6Var.b);
            return new w47(i5, iU + iR, i6, iU2 + iR);
        } finally {
            scrollCaptureSession2.getSurface().unlockCanvasAndPost(canvasLockHardwareCanvas);
        }
        v52 v52Var = new v52((byte) 14);
        n03Var.v = scrollCaptureSession;
        n03Var.w = w47Var;
        n03Var.x = i;
        n03Var.y = i2;
        n03Var.B = 2;
        yb3 yb3Var = n03Var.t;
        yb3Var.getClass();
        if (rn3.B(yb3Var).K(n03Var, v52Var) != jc3Var) {
            scrollCaptureSession2 = scrollCaptureSession;
            i3 = i2;
            w47Var2 = w47Var;
            i4 = i;
            iU = zsk.u(i4 - ul8.R(zk6Var.b), 0, zk6Var.a);
            iU2 = zsk.u(i3 - ul8.R(zk6Var.b), 0, zk6Var.a);
            i5 = w47Var2.a;
            i6 = w47Var2.c;
            if (iU == iU2) {
                return w47.e;
            }
            canvasLockHardwareCanvas = scrollCaptureSession2.getSurface().lockHardwareCanvas();
            canvasLockHardwareCanvas.save();
            canvasLockHardwareCanvas.translate(-i5, -iU);
            w47 w47Var5 = this.b;
            canvasLockHardwareCanvas.translate(-w47Var5.a, -w47Var5.b);
            this.d.getRootView().draw(canvasLockHardwareCanvas);
            int iR2 = ul8.R(zk6Var.b);
            return new w47(i5, iU + iR2, i6, iU2 + iR2);
        }
        return jc3Var;
    }

    public final void onScrollCaptureEnd(Runnable runnable) {
        i53.A(this.e, oca.t, null, new a0((byte) 27, (ja3) null, (Object) this, (Object) runnable), 2);
    }

    public final void onScrollCaptureImageRequest(ScrollCaptureSession scrollCaptureSession, CancellationSignal cancellationSignal, Rect rect, Consumer consumer) {
        p4g p4gVarA = i53.A(this.e, null, null, new m03(this, scrollCaptureSession, rect, consumer, null), 3);
        p4gVarA.W(new j0((Object) cancellationSignal, (byte) 21));
        cancellationSignal.setOnCancelListener(new q03(p4gVarA, (byte) 0));
    }

    public final void onScrollCaptureSearch(CancellationSignal cancellationSignal, Consumer consumer) {
        consumer.accept(n7b.d0(this.b));
    }

    public final void onScrollCaptureStart(ScrollCaptureSession scrollCaptureSession, CancellationSignal cancellationSignal, Runnable runnable) {
        this.f.b = 0.0f;
        this.c.a.setValue(Boolean.TRUE);
        runnable.run();
    }
}
