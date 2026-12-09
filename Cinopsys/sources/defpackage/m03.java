package defpackage;

import android.graphics.Rect;
import android.view.ScrollCaptureSession;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes2.dex */
public final class m03 extends ojg implements ut5 {
    public final /* synthetic */ Consumer A;
    public boolean w;
    public final /* synthetic */ p03 x;
    public final /* synthetic */ ScrollCaptureSession y;
    public final /* synthetic */ Rect z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m03(p03 p03Var, ScrollCaptureSession scrollCaptureSession, Rect rect, Consumer consumer, ja3 ja3Var) {
        super(2, ja3Var);
        this.x = p03Var;
        this.y = scrollCaptureSession;
        this.z = rect;
        this.A = consumer;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        return ((m03) v((ja3) obj2, (hc3) obj)).x(woi.a);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        return new m03(this.x, this.y, this.z, this.A, ja3Var);
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        boolean z = this.w;
        if (!z) {
            d26.N(obj);
            ScrollCaptureSession scrollCaptureSession = this.y;
            Rect rect = this.z;
            w47 w47Var = new w47(rect.left, rect.top, rect.right, rect.bottom);
            this.w = true;
            obj = this.x.a(scrollCaptureSession, w47Var, this);
            jc3 jc3Var = jc3.q;
            if (obj == jc3Var) {
                return jc3Var;
            }
        } else {
            if (!z) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(obj);
        }
        this.A.accept(n7b.d0((w47) obj));
        return woi.a;
    }
}
