package defpackage;

import android.os.Trace;
import android.view.Choreographer;
import android.view.Display;
import android.view.View;
import java.util.PriorityQueue;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class zw implements cqb, View.OnAttachStateChangeListener, Runnable, Choreographer.FrameCallback {
    public static long A;
    public final View q;
    public boolean u;
    public boolean x;
    public long y;
    public long z;
    public final PriorityQueue t = new PriorityQueue(11, new xw(0));
    public final Choreographer v = Choreographer.getInstance();
    public final yw w = new yw();

    /* JADX WARN: Code duplicated, block: B:9:0x003f  */
    public zw(View view) {
        float refreshRate;
        this.q = view;
        if (A == 0) {
            Display display = view.getDisplay();
            if (!view.isInEditMode() && display != null) {
                refreshRate = display.getRefreshRate();
                refreshRate = refreshRate < 30.0f ? 60.0f : refreshRate;
            }
            A = (long) (1.0E9f / refreshRate);
        }
        view.addOnAttachStateChangeListener(this);
        if (view.isAttachedToWindow()) {
            this.x = true;
        }
    }

    @Override // defpackage.cqb
    public final void a(bqb bqbVar) {
        this.t.add(new nrb(1, bqbVar));
        if (this.u) {
            return;
        }
        this.u = true;
        this.q.post(this);
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        if (this.x) {
            this.y = j;
            this.q.post(this);
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        this.x = true;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        this.x = false;
        this.q.removeCallbacks(this);
        this.v.removeFrameCallback(this);
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        boolean z2;
        boolean z3;
        boolean zC;
        PriorityQueue priorityQueue = this.t;
        if (!priorityQueue.isEmpty() && this.u && this.x) {
            View view = this.q;
            if (view.getWindowVisibility() == 0) {
                long jMax = Math.max(this.y, TimeUnit.MILLISECONDS.toNanos(view.getDrawingTime()));
                boolean z4 = true;
                if (System.nanoTime() - jMax <= (A << 1)) {
                    z = false;
                    z2 = false;
                } else if (this.z == jMax) {
                    jMax = System.nanoTime();
                    z2 = false;
                    z = true;
                } else {
                    this.z = jMax;
                    view.post(this);
                    z = false;
                    z2 = true;
                }
                long j = jMax + A;
                yw ywVar = this.w;
                ywVar.a = j;
                while (true) {
                    if (!priorityQueue.isEmpty()) {
                        long jA = ywVar.a();
                        if (jA <= 0) {
                            break;
                        }
                        ry.w("compose:lazy:prefetch:available_time_nanos", jA);
                        if (z) {
                            Trace.beginSection("compose:lazy:prefetch:idle_frame");
                            try {
                                Object objPeek = priorityQueue.peek();
                                objPeek.getClass();
                                zC = ((nrb) objPeek).b().c(ywVar);
                                if (!zC) {
                                    priorityQueue.poll();
                                }
                                Trace.endSection();
                                z3 = false;
                            } catch (Throwable th) {
                                Trace.endSection();
                                throw th;
                            }
                        } else {
                            Object objPeek2 = priorityQueue.peek();
                            objPeek2.getClass();
                            boolean zC2 = ((nrb) objPeek2).b().c(ywVar);
                            if (!zC2) {
                                priorityQueue.poll();
                            }
                            z3 = z;
                            zC = zC2;
                        }
                        if (zC) {
                            break;
                        } else {
                            z = z3;
                        }
                    } else {
                        z4 = false;
                        break;
                    }
                }
                if (z2) {
                    return;
                }
                if (z4) {
                    this.v.postFrameCallback(this);
                    return;
                } else {
                    this.u = false;
                    return;
                }
            }
        }
        this.u = false;
    }
}
