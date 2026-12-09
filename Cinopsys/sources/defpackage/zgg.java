package defpackage;

import android.database.Cursor;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class zgg extends chg {
    public byte[][] A;
    public Cursor B;
    public int[] w;
    public long[] x;
    public double[] y;
    public String[] z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zgg(rr5 rr5Var, String str) {
        super(rr5Var, str, (byte) 0);
        str.getClass();
        this.w = new int[0];
        this.x = new long[0];
        this.y = new double[0];
        this.z = new String[0];
        this.A = new byte[0][];
    }

    public static void l(Cursor cursor, int i) {
        if (i < 0 || i >= cursor.getColumnCount()) {
            q7b.j0(25, "column index out of range");
            throw null;
        }
    }

    @Override // defpackage.jjd
    public final void A(int i, String str) {
        str.getClass();
        c();
        g(3, i);
        this.w[i] = 3;
        this.z[i] = str;
    }

    @Override // defpackage.jjd
    public final String L(int i) {
        c();
        Cursor cursorM = m();
        l(cursorM, i);
        String string = cursorM.getString(i);
        string.getClass();
        return string;
    }

    @Override // defpackage.jjd
    public final boolean Z() {
        c();
        i();
        Cursor cursor = this.B;
        if (cursor != null) {
            return cursor.moveToNext();
        }
        ds.r("Required value was null.");
        return false;
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        if (!this.v) {
            k();
            reset();
        }
        this.v = true;
    }

    @Override // defpackage.jjd
    public final void e(int i, long j) {
        c();
        g(1, i);
        this.w[i] = 1;
        this.x[i] = j;
    }

    @Override // defpackage.jjd
    public final void f(int i, byte[] bArr) {
        c();
        g(4, i);
        this.w[i] = 4;
        this.A[i] = bArr;
    }

    public final void g(int i, int i2) {
        int i3 = i2 + 1;
        int[] iArr = this.w;
        if (iArr.length < i3) {
            this.w = Arrays.copyOf(iArr, i3);
        }
        if (i == 1) {
            long[] jArr = this.x;
            if (jArr.length < i3) {
                this.x = Arrays.copyOf(jArr, i3);
                return;
            }
            return;
        }
        if (i == 2) {
            double[] dArr = this.y;
            if (dArr.length < i3) {
                this.y = Arrays.copyOf(dArr, i3);
                return;
            }
            return;
        }
        if (i == 3) {
            String[] strArr = this.z;
            if (strArr.length < i3) {
                this.z = (String[]) Arrays.copyOf(strArr, i3);
                return;
            }
            return;
        }
        if (i == 4) {
            byte[][] bArr = this.A;
            if (bArr.length < i3) {
                this.A = (byte[][]) Arrays.copyOf(bArr, i3);
            }
        }
    }

    @Override // defpackage.jjd
    public final byte[] getBlob(int i) {
        c();
        Cursor cursorM = m();
        l(cursorM, i);
        byte[] blob = cursorM.getBlob(i);
        blob.getClass();
        return blob;
    }

    @Override // defpackage.jjd
    public final int getColumnCount() {
        c();
        i();
        Cursor cursor = this.B;
        if (cursor != null) {
            return cursor.getColumnCount();
        }
        return 0;
    }

    @Override // defpackage.jjd
    public final String getColumnName(int i) {
        c();
        i();
        Cursor cursor = this.B;
        if (cursor == null) {
            ds.r("Required value was null.");
            return null;
        }
        l(cursor, i);
        String columnName = cursor.getColumnName(i);
        columnName.getClass();
        return columnName;
    }

    @Override // defpackage.jjd
    public final double getDouble(int i) {
        c();
        Cursor cursorM = m();
        l(cursorM, i);
        return cursorM.getDouble(i);
    }

    @Override // defpackage.jjd
    public final long getLong(int i) {
        c();
        Cursor cursorM = m();
        l(cursorM, i);
        return cursorM.getLong(i);
    }

    @Override // defpackage.jjd
    public final void h(double d, int i) {
        c();
        g(2, i);
        this.w[i] = 2;
        this.y[i] = d;
    }

    public final void i() {
        if (this.B == null) {
            this.B = this.t.v(new ehd(this));
        }
    }

    @Override // defpackage.jjd
    public final boolean isNull(int i) {
        c();
        Cursor cursorM = m();
        l(cursorM, i);
        return cursorM.isNull(i);
    }

    @Override // defpackage.jjd
    public final void j(int i) {
        c();
        g(5, i);
        this.w[i] = 5;
    }

    @Override // defpackage.chg, defpackage.jjd
    public final void k() {
        c();
        this.w = new int[0];
        this.x = new long[0];
        this.y = new double[0];
        this.z = new String[0];
        this.A = new byte[0][];
    }

    public final Cursor m() {
        Cursor cursor = this.B;
        if (cursor != null) {
            return cursor;
        }
        q7b.j0(21, "no row");
        throw null;
    }

    @Override // defpackage.chg, defpackage.jjd
    public final void reset() {
        c();
        Cursor cursor = this.B;
        if (cursor != null) {
            cursor.close();
        }
        this.B = null;
    }
}
