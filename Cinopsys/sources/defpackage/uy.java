package defpackage;

import android.view.Choreographer;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class uy implements Choreographer.FrameCallback, Runnable {
    public final /* synthetic */ vy q;

    public uy(vy vyVar) {
        this.q = vyVar;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        this.q.v.removeCallbacks(this);
        this.q.j0();
        vy vyVar = this.q;
        synchronized (vyVar.w) {
            if (vyVar.B) {
                vyVar.B = false;
                ArrayList arrayList = vyVar.y;
                vyVar.y = vyVar.z;
                vyVar.z = arrayList;
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    ((Choreographer.FrameCallback) arrayList.get(i)).doFrame(j);
                }
                arrayList.clear();
            }
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.q.j0();
        vy vyVar = this.q;
        synchronized (vyVar.w) {
            if (vyVar.y.isEmpty()) {
                vyVar.u.removeFrameCallback(this);
                vyVar.B = false;
            }
        }
    }
}
