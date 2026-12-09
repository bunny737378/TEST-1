package defpackage;

import java.io.IOException;
import java.util.Iterator;
import java.util.concurrent.ConcurrentLinkedQueue;

/* JADX INFO: loaded from: classes.dex */
public final class hc4 extends hyg {
    public final /* synthetic */ byte e;
    public final /* synthetic */ Object f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ hc4(Object obj, String str, byte b) {
        super(str, true);
        this.e = b;
        this.f = obj;
    }

    @Override // defpackage.hyg
    public final long a() {
        long j;
        vyc vycVar;
        int i = 0;
        long j2 = -1;
        switch (this.e) {
            case 0:
                kc4 kc4Var = (kc4) this.f;
                synchronized (kc4Var) {
                    if (kc4Var.E && !kc4Var.F) {
                        try {
                            kc4Var.B();
                        } catch (IOException unused) {
                            kc4Var.G = true;
                        }
                        try {
                            if (kc4Var.p()) {
                                kc4Var.y();
                                kc4Var.B = 0;
                            }
                        } catch (IOException unused2) {
                            kc4Var.H = true;
                            pyc pycVar = kc4Var.z;
                            if (pycVar != null) {
                                mhk.b(pycVar);
                            }
                            kc4Var.z = new pyc(new wi1());
                        }
                    }
                    break;
                }
                return -1L;
            case 1:
                kn4 kn4Var = (kn4) this.f;
                long jNanoTime = System.nanoTime();
                long j3 = (jNanoTime - kn4Var.q) + 1;
                Iterator it = ((ConcurrentLinkedQueue) kn4Var.v).iterator();
                it.getClass();
                long j4 = Long.MAX_VALUE;
                vyc vycVar2 = null;
                long j5 = j3;
                vyc vycVar3 = null;
                int i2 = 0;
                while (it.hasNext()) {
                    long j6 = j2;
                    vyc vycVar4 = (vyc) it.next();
                    vycVar4.getClass();
                    synchronized (vycVar4) {
                        if (kn4Var.a(vycVar4, jNanoTime) > 0) {
                            i2++;
                        } else {
                            long j7 = j5;
                            long j8 = vycVar4.q;
                            if (j8 < j7) {
                                vycVar3 = vycVar4;
                                j7 = j8;
                            }
                            i++;
                            if (j8 < j4) {
                                vycVar2 = vycVar4;
                                j4 = j8;
                            }
                            j5 = j7;
                        }
                    }
                    j2 = j6;
                }
                long j9 = j2;
                long j10 = j5;
                if (vycVar3 != null) {
                    vycVar = vycVar3;
                    j = j10;
                } else if (i > 5) {
                    j = j4;
                    vycVar = vycVar2;
                } else {
                    j = j9;
                    vycVar = null;
                }
                if (vycVar == null) {
                    if (vycVar2 != null) {
                        return (j4 + kn4Var.q) - jNanoTime;
                    }
                    return i2 > 0 ? kn4Var.q : j9;
                }
                synchronized (vycVar) {
                    if (!vycVar.p.isEmpty() || vycVar.q != j) {
                        return 0L;
                    }
                    vycVar.j = true;
                    ((ConcurrentLinkedQueue) kn4Var.v).remove(vycVar);
                    ohk.c(vycVar.e);
                    if (!((ConcurrentLinkedQueue) kn4Var.v).isEmpty()) {
                        return 0L;
                    }
                    ((nyg) kn4Var.t).a();
                    return 0L;
                }
            default:
                ((et5) this.f).b();
                return -1L;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hc4(String str, boolean z, et5 et5Var) {
        super(str, z);
        this.e = (byte) 2;
        this.f = et5Var;
    }
}
