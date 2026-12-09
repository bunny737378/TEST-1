package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class zo0 {
    public int a;
    public boolean b;
    public boolean c;
    public byte d;

    public final ap0 a() {
        if (this.d == 7) {
            return new ap0(this.a, this.b, this.c);
        }
        StringBuilder sb = new StringBuilder();
        if ((this.d & 1) == 0) {
            sb.append(" trigger");
        }
        if ((this.d & 2) == 0) {
            sb.append(" isHeapDumpCollectionEnabled");
        }
        if ((this.d & 4) == 0) {
            sb.append(" wasHeapDumpGenerated");
        }
        ds.r(tb2.o("Missing required properties:", sb));
        return null;
    }

    public final void b(boolean z) {
        this.b = z;
        this.d = (byte) (this.d | 2);
    }

    public final void c(int i) {
        this.a = i;
        this.d = (byte) (this.d | 1);
    }

    public final void d(boolean z) {
        this.c = z;
        this.d = (byte) (this.d | 4);
    }
}
