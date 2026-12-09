package defpackage;

import android.os.Trace;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes2.dex */
public final class r7b {
    public final r13 a;
    public final l13 b;
    public final uu5 c;
    public final ut5 d;
    public final boolean e;
    public final t f;
    public final Object g;
    public final AtomicReference h = new AtomicReference(t7b.u);
    public long i = bn1.z();
    public z3a j;
    public final hta k;
    public final w1 l;

    public r7b(r13 r13Var, l13 l13Var, uu5 uu5Var, b4a b4aVar, ut5 ut5Var, boolean z, t tVar, Object obj) {
        this.a = r13Var;
        this.b = l13Var;
        this.c = uu5Var;
        this.d = ut5Var;
        this.e = z;
        this.f = tVar;
        this.g = obj;
        z3a z3aVar = eod.a;
        z3aVar.getClass();
        this.j = z3aVar;
        hta htaVar = new hta();
        htaVar.h(b4aVar, uu5Var.E());
        this.k = htaVar;
        this.l = new w1(tVar.t, (byte) 22);
    }

    public final void a() throws Exception {
        AtomicReference atomicReference = this.h;
        try {
            switch (((t7b) atomicReference.get()).ordinal()) {
                case 0:
                    throw new IllegalStateException("The paused composition is invalid because of a previous exception");
                case 1:
                    throw new IllegalStateException("The paused composition has been cancelled");
                case 2:
                case 3:
                case 4:
                    throw new IllegalStateException("The paused composition has not completed yet");
                case 5:
                    b();
                    t7b t7bVar = t7b.x;
                    t7b t7bVar2 = t7b.y;
                    while (!atomicReference.compareAndSet(t7bVar, t7bVar2)) {
                        if (atomicReference.get() != t7bVar) {
                            gpb.b("Unexpected state change from: " + t7bVar + " to: " + t7bVar2 + ".");
                            return;
                        }
                    }
                    return;
                case 6:
                    throw new IllegalStateException("The paused composition has already been applied");
                default:
                    throw new wv2();
            }
        } catch (Exception e) {
            atomicReference.set(t7b.q);
            throw e;
        }
    }

    public final void b() {
        Trace.beginSection("PausedComposition:applyChanges");
        try {
            synchronized (this.g) {
                try {
                    this.l.m0(this.f, this.k);
                    this.k.d();
                    this.k.e();
                    this.k.c();
                    this.a.J = null;
                } catch (Throwable th) {
                    this.k.c();
                    this.a.J = null;
                    throw th;
                }
            }
            Trace.endSection();
        } catch (Throwable th2) {
            Trace.endSection();
            throw th2;
        }
    }

    public final void c() {
        z3a z3aVar;
        this.h.set(t7b.t);
        hta htaVar = this.k;
        if (((z3a) htaVar.d).h()) {
            z3aVar = (z3a) htaVar.d;
            z3a z3aVar2 = eod.a;
            htaVar.d = new z3a();
            ((h4a) htaVar.c).i();
        } else {
            z3aVar = null;
        }
        htaVar.c();
        r13 r13Var = this.a;
        r13Var.J = null;
        if (z3aVar != null) {
            r13Var.N.k = z3aVar;
            r13Var.P = (byte) 2;
        }
    }

    public final w1 d() {
        return this.l;
    }

    public final hta e() {
        return this.k;
    }

    public final boolean f() {
        return ((t7b) this.h.get()).compareTo(t7b.x) >= 0;
    }

    public final boolean g() {
        return this.h.get() == t7b.w && this.i == bn1.z();
    }

    public final void h() {
        AtomicReference atomicReference;
        t7b t7bVar;
        t7b t7bVar2;
        do {
            atomicReference = this.h;
            t7bVar = t7b.v;
            t7bVar2 = t7b.x;
            if (atomicReference.compareAndSet(t7bVar, t7bVar2)) {
                return;
            }
        } while (atomicReference.get() == t7bVar);
        gpb.b("Unexpected state change from: " + t7bVar + " to: " + t7bVar2 + ".");
    }

    public final void i() {
        AtomicReference atomicReference;
        t7b t7bVar;
        do {
            atomicReference = this.h;
            t7bVar = t7b.x;
            if (atomicReference.compareAndSet(t7bVar, t7b.v)) {
                return;
            }
        } while (atomicReference.get() == t7bVar);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:24:0x007d A[Catch: Exception -> 0x0149, TryCatch #1 {Exception -> 0x0149, blocks: (B:3:0x0004, B:6:0x001d, B:7:0x0022, B:8:0x0023, B:9:0x002a, B:10:0x002b, B:11:0x0032, B:12:0x0033, B:13:0x003d, B:14:0x003e, B:16:0x0044, B:18:0x004a, B:19:0x0065, B:21:0x0075, B:22:0x0077, B:24:0x007d, B:26:0x0083, B:27:0x009e, B:29:0x00a6, B:31:0x00ac, B:32:0x00ae, B:34:0x00b4, B:36:0x00ba, B:37:0x00d5, B:40:0x00dd, B:43:0x00ec, B:45:0x00f0, B:48:0x00f9, B:47:0x00f4, B:49:0x00fe, B:50:0x0100, B:52:0x0106, B:54:0x010c, B:55:0x0127, B:57:0x012f, B:61:0x0138, B:62:0x0139, B:63:0x0140, B:64:0x0141, B:65:0x0148, B:41:0x00e2, B:20:0x0067), top: B:71:0x0004, inners: #0, #2 }] */
    /* JADX WARN: Code duplicated, block: B:29:0x00a6 A[Catch: Exception -> 0x0149, TryCatch #1 {Exception -> 0x0149, blocks: (B:3:0x0004, B:6:0x001d, B:7:0x0022, B:8:0x0023, B:9:0x002a, B:10:0x002b, B:11:0x0032, B:12:0x0033, B:13:0x003d, B:14:0x003e, B:16:0x0044, B:18:0x004a, B:19:0x0065, B:21:0x0075, B:22:0x0077, B:24:0x007d, B:26:0x0083, B:27:0x009e, B:29:0x00a6, B:31:0x00ac, B:32:0x00ae, B:34:0x00b4, B:36:0x00ba, B:37:0x00d5, B:40:0x00dd, B:43:0x00ec, B:45:0x00f0, B:48:0x00f9, B:47:0x00f4, B:49:0x00fe, B:50:0x0100, B:52:0x0106, B:54:0x010c, B:55:0x0127, B:57:0x012f, B:61:0x0138, B:62:0x0139, B:63:0x0140, B:64:0x0141, B:65:0x0148, B:41:0x00e2, B:20:0x0067), top: B:71:0x0004, inners: #0, #2 }] */
    /* JADX WARN: Code duplicated, block: B:57:0x012f A[Catch: Exception -> 0x0149, TRY_LEAVE, TryCatch #1 {Exception -> 0x0149, blocks: (B:3:0x0004, B:6:0x001d, B:7:0x0022, B:8:0x0023, B:9:0x002a, B:10:0x002b, B:11:0x0032, B:12:0x0033, B:13:0x003d, B:14:0x003e, B:16:0x0044, B:18:0x004a, B:19:0x0065, B:21:0x0075, B:22:0x0077, B:24:0x007d, B:26:0x0083, B:27:0x009e, B:29:0x00a6, B:31:0x00ac, B:32:0x00ae, B:34:0x00b4, B:36:0x00ba, B:37:0x00d5, B:40:0x00dd, B:43:0x00ec, B:45:0x00f0, B:48:0x00f9, B:47:0x00f4, B:49:0x00fe, B:50:0x0100, B:52:0x0106, B:54:0x010c, B:55:0x0127, B:57:0x012f, B:61:0x0138, B:62:0x0139, B:63:0x0140, B:64:0x0141, B:65:0x0148, B:41:0x00e2, B:20:0x0067), top: B:71:0x0004, inners: #0, #2 }] */
    /* JADX WARN: Code duplicated, block: B:78:0x0083 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:79:? A[LOOP:1: B:22:0x0077->B:79:?, LOOP_END, SYNTHETIC] */
    public final boolean j(nre nreVar) throws Exception {
        long j;
        t7b t7bVar = t7b.w;
        AtomicReference atomicReference = this.h;
        try {
            int iOrdinal = ((t7b) atomicReference.get()).ordinal();
            t7b t7bVar2 = t7b.v;
            r13 r13Var = this.a;
            l13 l13Var = this.b;
            switch (iOrdinal) {
                case 0:
                    throw new IllegalStateException("The paused composition is invalid because of a previous exception");
                case 1:
                    throw new IllegalStateException("The paused composition has been cancelled");
                case 2:
                    uu5 uu5Var = this.c;
                    boolean z = this.e;
                    if (z) {
                        uu5Var.z = 0;
                        uu5Var.y = true;
                    }
                    this.j = l13Var.b(r13Var, nreVar, this.d);
                    if (z) {
                        if (uu5Var.G || uu5Var.z != 0) {
                            gpb.a("Cannot disable reuse from root if it was caused by other groups");
                        }
                        uu5Var.z = -1;
                        uu5Var.y = false;
                    }
                    t7b t7bVar3 = t7b.u;
                    while (!atomicReference.compareAndSet(t7bVar3, t7bVar2)) {
                        if (atomicReference.get() != t7bVar3) {
                            gpb.b("Unexpected state change from: " + t7bVar3 + " to: " + t7bVar2 + ".");
                            if (this.j.g()) {
                                h();
                            }
                            return f();
                        }
                    }
                    if (this.j.g()) {
                        h();
                    }
                    return f();
                case 3:
                    try {
                        while (!atomicReference.compareAndSet(t7bVar2, t7bVar)) {
                            if (atomicReference.get() != t7bVar2) {
                                gpb.b("Unexpected state change from: " + t7bVar2 + " to: " + t7bVar + ".");
                                j = this.i;
                                this.i = bn1.z();
                                this.j = l13Var.q(r13Var, nreVar, this.j);
                                this.i = j;
                                while (!atomicReference.compareAndSet(t7bVar, t7bVar2)) {
                                    if (atomicReference.get() != t7bVar) {
                                        gpb.b("Unexpected state change from: " + t7bVar + " to: " + t7bVar2 + ".");
                                        if (this.j.g()) {
                                            h();
                                        }
                                        return f();
                                    }
                                }
                                if (this.j.g()) {
                                    h();
                                }
                                return f();
                            }
                        }
                        this.i = bn1.z();
                        this.j = l13Var.q(r13Var, nreVar, this.j);
                        this.i = j;
                        while (!atomicReference.compareAndSet(t7bVar, t7bVar2)) {
                            if (atomicReference.get() != t7bVar) {
                                gpb.b("Unexpected state change from: " + t7bVar + " to: " + t7bVar2 + ".");
                                if (this.j.g()) {
                                    h();
                                }
                                return f();
                            }
                        }
                        if (this.j.g()) {
                            h();
                        }
                        return f();
                    } catch (Throwable th) {
                        this.i = j;
                        while (!atomicReference.compareAndSet(t7bVar, t7bVar2)) {
                            if (atomicReference.get() != t7bVar) {
                                gpb.b("Unexpected state change from: " + t7bVar + " to: " + t7bVar2 + ".");
                                throw th;
                            }
                        }
                        throw th;
                    }
                    j = this.i;
                case 4:
                    g13.b("Recursive call to resume()");
                    throw new wv2();
                case 5:
                    throw new IllegalStateException("Pausable composition is complete and apply() should be applied");
                case 6:
                    throw new IllegalStateException("The paused composition has been applied");
                default:
                    throw new wv2();
            }
        } catch (Exception e) {
            atomicReference.set(t7b.q);
            throw e;
        }
    }
}
