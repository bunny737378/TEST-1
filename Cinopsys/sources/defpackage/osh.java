package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class osh {
    public static final pq6 b = new pq6(new r8g(20), new j4h(24), 29);
    public final f4b a;

    public osh(String str) {
        this.a = tl8.B(str);
    }

    public final String a() {
        return (String) this.a.getValue();
    }

    public final void b(String str) {
        if (xcg.X0(str)) {
            ds.i("videoKey must be non-blank");
        } else {
            if (e77.i(a(), str)) {
                return;
            }
            this.a.setValue(str);
        }
    }

    public final void c() {
        if (a() == null) {
            return;
        }
        this.a.setValue(null);
    }
}
