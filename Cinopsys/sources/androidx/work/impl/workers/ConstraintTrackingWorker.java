package androidx.work.impl.workers;

import android.content.Context;
import android.os.Build;
import androidx.work.CoroutineWorker;
import androidx.work.WorkerParameters;
import defpackage.ac3;
import defpackage.bdk;
import defpackage.bv3;
import defpackage.bwj;
import defpackage.cg5;
import defpackage.d26;
import defpackage.d63;
import defpackage.df8;
import defpackage.ds;
import defpackage.e77;
import defpackage.frh;
import defpackage.gck;
import defpackage.gdk;
import defpackage.i53;
import defpackage.ja3;
import defpackage.jc3;
import defpackage.k6;
import defpackage.k78;
import defpackage.kd;
import defpackage.l78;
import defpackage.la3;
import defpackage.n78;
import defpackage.na6;
import defpackage.o78;
import defpackage.ql2;
import defpackage.t53;
import defpackage.tbk;
import defpackage.vjd;
import defpackage.w53;
import defpackage.x53;
import defpackage.y53;
import defpackage.z53;
import java.util.ArrayList;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes2.dex */
public final class ConstraintTrackingWorker extends CoroutineWorker {
    public final WorkerParameters g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ConstraintTrackingWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
        context.getClass();
        workerParameters.getClass();
        this.g = workerParameters;
    }

    @Override // androidx.work.CoroutineWorker
    public final Object c(ja3 ja3Var) {
        Executor executor = this.b.e;
        executor.getClass();
        return i53.T(e77.w(executor), new k6((Object) this, (ja3) null, (byte) 14), ja3Var);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object g(o78 o78Var, na6 na6Var, bdk bdkVar, la3 la3Var) {
        x53 x53Var;
        if (la3Var instanceof x53) {
            x53Var = (x53) la3Var;
            int i = x53Var.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                x53Var.x = i - Integer.MIN_VALUE;
            } else {
                x53Var = new x53(this, la3Var);
            }
        } else {
            x53Var = new x53(this, la3Var);
        }
        Object objQ = x53Var.v;
        int i2 = x53Var.x;
        if (i2 == 0) {
            d26.N(objQ);
            y53 y53Var = new y53(o78Var, na6Var, bdkVar, null, (byte) 0);
            x53Var.x = 1;
            objQ = bv3.q(x53Var, y53Var);
            jc3 jc3Var = jc3.q;
            if (objQ == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(objQ);
        }
        objQ.getClass();
        return objQ;
    }

    /* JADX WARN: Code duplicated, block: B:56:0x0149  */
    /* JADX WARN: Code duplicated, block: B:58:0x014d  */
    /* JADX WARN: Code duplicated, block: B:60:0x0153  */
    /* JADX WARN: Code duplicated, block: B:61:0x0156  */
    /* JADX WARN: Code duplicated, block: B:63:0x015c  */
    /* JADX WARN: Code duplicated, block: B:64:0x0161  */
    /* JADX WARN: Code duplicated, block: B:66:0x0165  */
    /* JADX WARN: Code duplicated, block: B:68:0x0170  */
    /* JADX WARN: Code duplicated, block: B:72:0x017a  */
    /* JADX WARN: Code duplicated, block: B:74:0x0180  */
    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    public final Object h(la3 la3Var) {
        z53 z53Var;
        Object obj;
        o78 o78Var;
        AtomicInteger atomicInteger;
        int i;
        ConstraintTrackingWorker constraintTrackingWorker = this;
        WorkerParameters workerParameters = constraintTrackingWorker.g;
        if (la3Var instanceof z53) {
            z53Var = (z53) la3Var;
            int i2 = z53Var.y;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                z53Var.y = i2 - Integer.MIN_VALUE;
            } else {
                z53Var = new z53(constraintTrackingWorker, la3Var);
            }
        } else {
            z53Var = new z53(constraintTrackingWorker, la3Var);
        }
        z53 z53Var2 = z53Var;
        Object objT = z53Var2.w;
        int i3 = z53Var2.y;
        if (i3 != 0) {
            if (i3 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            o78Var = z53Var2.v;
            try {
                d26.N(objT);
                obj = null;
                return (n78) objT;
            } catch (CancellationException e) {
                e = e;
                obj = null;
                atomicInteger = constraintTrackingWorker.c;
                if (atomicInteger.get() == -256) {
                    if (Build.VERSION.SDK_INT < 31) {
                        i = -512;
                    } else if (atomicInteger.get() != -256) {
                        i = atomicInteger.get();
                    } else {
                        if (!(e instanceof w53)) {
                            ds.r("Unreachable");
                            return obj;
                        }
                        i = ((w53) e).q;
                    }
                    o78Var.c.compareAndSet(-256, i);
                } else {
                    if (Build.VERSION.SDK_INT < 31) {
                        i = -512;
                    } else if (atomicInteger.get() != -256) {
                        i = atomicInteger.get();
                    } else {
                        if (!(e instanceof w53)) {
                            ds.r("Unreachable");
                            return obj;
                        }
                        i = ((w53) e).q;
                    }
                    o78Var.c.compareAndSet(-256, i);
                }
                if (e instanceof w53) {
                    return new l78();
                }
                throw e;
            }
        }
        d26.N(objT);
        WorkerParameters workerParameters2 = constraintTrackingWorker.b;
        String strB = workerParameters2.b.b("androidx.work.impl.workers.ConstraintTrackingWorker.ARGUMENT_CLASS_NAME");
        if (strB == null || strB.length() == 0) {
            df8.e().c(d63.a, "No worker to delegate to.");
            return new k78();
        }
        Context context = constraintTrackingWorker.a;
        gck gckVarE = gck.e(context);
        gckVarE.getClass();
        gdk gdkVarW = gckVarE.c.w();
        String string = workerParameters2.a.toString();
        string.getClass();
        bdk bdkVarE = gdkVarW.e(string);
        if (bdkVarE == null) {
            return new k78();
        }
        frh frhVar = gckVarE.j;
        frhVar.getClass();
        na6 na6Var = new na6(frhVar);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = na6Var.a;
        int size = arrayList2.size();
        obj = null;
        int i4 = 0;
        while (i4 < size) {
            Object obj2 = arrayList2.get(i4);
            i4++;
            if (((t53) obj2).a(bdkVarE)) {
                arrayList.add(obj2);
            }
        }
        if (!arrayList.isEmpty()) {
            df8.e().a(tbk.a, cg5.n("Work ", bdkVarE.a, " constrained by ", ql2.R0(arrayList, null, null, null, new bwj((byte) 15, false), 31)));
        }
        if (!arrayList.isEmpty()) {
            String str = d63.a;
            df8.e().a(str, "Constraints not met for delegate " + strB + ". Requesting retry.");
            return new l78();
        }
        df8.e().a(d63.a, "Constraints met for delegate ".concat(strB));
        try {
            o78 o78VarO = workerParameters2.h.o(context, strB, workerParameters);
            vjd vjdVar = workerParameters.g.e;
            vjdVar.getClass();
            try {
                ac3 ac3VarW = e77.w(vjdVar);
                o78Var = o78VarO;
                constraintTrackingWorker = this;
                try {
                    kd kdVar = new kd((Object) constraintTrackingWorker, (Object) o78Var, (Object) na6Var, (Object) bdkVarE, (ja3) null, (byte) 10);
                    z53Var2.v = o78Var;
                    z53Var2.y = 1;
                    objT = i53.T(ac3VarW, kdVar, z53Var2);
                    jc3 jc3Var = jc3.q;
                    if (objT == jc3Var) {
                        return jc3Var;
                    }
                    return (n78) objT;
                } catch (CancellationException e2) {
                    e = e2;
                    atomicInteger = constraintTrackingWorker.c;
                    if (atomicInteger.get() == -256) {
                        if (Build.VERSION.SDK_INT < 31) {
                            i = -512;
                        } else if (atomicInteger.get() != -256) {
                            i = atomicInteger.get();
                        } else {
                            if (!(e instanceof w53)) {
                                ds.r("Unreachable");
                                return obj;
                            }
                            i = ((w53) e).q;
                        }
                        o78Var.c.compareAndSet(-256, i);
                    } else {
                        if (Build.VERSION.SDK_INT < 31) {
                            i = -512;
                        } else if (atomicInteger.get() != -256) {
                            i = atomicInteger.get();
                        } else {
                            if (!(e instanceof w53)) {
                                ds.r("Unreachable");
                                return obj;
                            }
                            i = ((w53) e).q;
                        }
                        o78Var.c.compareAndSet(-256, i);
                    }
                    if (e instanceof w53) {
                        return new l78();
                    }
                    throw e;
                }
            } catch (CancellationException e3) {
                e = e3;
                o78Var = o78VarO;
                constraintTrackingWorker = this;
                atomicInteger = constraintTrackingWorker.c;
                if (atomicInteger.get() == -256 || (e instanceof w53)) {
                    if (Build.VERSION.SDK_INT < 31) {
                        i = -512;
                    } else if (atomicInteger.get() != -256) {
                        i = atomicInteger.get();
                    } else {
                        if (!(e instanceof w53)) {
                            ds.r("Unreachable");
                            return obj;
                        }
                        i = ((w53) e).q;
                    }
                    o78Var.c.compareAndSet(-256, i);
                }
                if (e instanceof w53) {
                    return new l78();
                }
                throw e;
            }
        } catch (Throwable unused) {
            df8.e().a(d63.a, "No worker to delegate to.");
            gckVarE.b.getClass();
            return new k78();
        }
    }
}
