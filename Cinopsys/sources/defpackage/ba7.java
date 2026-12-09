package defpackage;

import java.util.ArrayList;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes.dex */
public final class ba7 implements qy6 {
    public static final /* synthetic */ long t;
    public static final /* synthetic */ long u;
    public static final /* synthetic */ long v;
    private volatile /* synthetic */ Object _exceptionsHolder$volatile;
    private volatile /* synthetic */ int _isCompleting$volatile = 0;
    private volatile /* synthetic */ Object _rootCause$volatile;
    public final ica q;

    static {
        Unsafe unsafe = gf0.a;
        u = unsafe.objectFieldOffset(ba7.class.getDeclaredField("_isCompleting$volatile"));
        v = unsafe.objectFieldOffset(ba7.class.getDeclaredField("_rootCause$volatile"));
        t = unsafe.objectFieldOffset(ba7.class.getDeclaredField("_exceptionsHolder$volatile"));
    }

    public ba7(ica icaVar, Throwable th) {
        this.q = icaVar;
        this._rootCause$volatile = th;
    }

    public final void a(Throwable th) {
        Throwable thB = b();
        if (thB == null) {
            gf0.a.putObjectVolatile(this, v, th);
            return;
        }
        if (th != thB) {
            Unsafe unsafe = gf0.a;
            long j = t;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (objectVolatile == null) {
                unsafe.putObjectVolatile(this, j, th);
                return;
            }
            if (!(objectVolatile instanceof Throwable)) {
                if (objectVolatile instanceof ArrayList) {
                    ((ArrayList) objectVolatile).add(th);
                    return;
                } else {
                    qp3.i("State is ", objectVolatile);
                    return;
                }
            }
            if (th == objectVolatile) {
                return;
            }
            ArrayList arrayList = new ArrayList(4);
            arrayList.add(objectVolatile);
            arrayList.add(th);
            unsafe.putObjectVolatile(this, j, arrayList);
        }
    }

    public final Throwable b() {
        return (Throwable) gf0.a.getObjectVolatile(this, v);
    }

    @Override // defpackage.qy6
    public final boolean c() {
        return b() == null;
    }

    @Override // defpackage.qy6
    public final ica d() {
        return this.q;
    }

    public final boolean e() {
        return b() != null;
    }

    public final boolean f() {
        return gf0.a.getIntVolatile(this, u) == 1;
    }

    public final ArrayList g(Throwable th) {
        ArrayList arrayList;
        Unsafe unsafe = gf0.a;
        long j = t;
        Object objectVolatile = unsafe.getObjectVolatile(this, j);
        if (objectVolatile == null) {
            arrayList = new ArrayList(4);
        } else if (objectVolatile instanceof Throwable) {
            ArrayList arrayList2 = new ArrayList(4);
            arrayList2.add(objectVolatile);
            arrayList = arrayList2;
        } else {
            if (!(objectVolatile instanceof ArrayList)) {
                qp3.i("State is ", objectVolatile);
                return null;
            }
            arrayList = (ArrayList) objectVolatile;
        }
        Throwable thB = b();
        if (thB != null) {
            arrayList.add(0, thB);
        }
        if (th != null && !th.equals(thB)) {
            arrayList.add(th);
        }
        unsafe.putObjectVolatile(this, j, ea7.e);
        return arrayList;
    }

    public final String toString() {
        return "Finishing[cancelling=" + e() + ", completing=" + f() + ", rootCause=" + b() + ", exceptions=" + gf0.a.getObjectVolatile(this, t) + ", list=" + this.q + ']';
    }
}
