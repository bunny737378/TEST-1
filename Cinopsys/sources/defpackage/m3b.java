package defpackage;

import android.graphics.Color;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class m3b {
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public boolean f;
    public int g;
    public int h;
    public float[] i;

    public m3b(int i, int i2) {
        this.a = Color.red(i);
        this.b = Color.green(i);
        this.c = Color.blue(i);
        this.d = i;
        this.e = i2;
    }

    public final void a() {
        if (this.f) {
            return;
        }
        int i = this.d;
        int iE = ln2.e(4.5f, -1, i);
        int iE2 = ln2.e(3.0f, -1, i);
        if (iE != -1 && iE2 != -1) {
            this.h = ln2.i(-1, iE);
            this.g = ln2.i(-1, iE2);
            this.f = true;
            return;
        }
        int iE3 = ln2.e(4.5f, -16777216, i);
        int iE4 = ln2.e(3.0f, -16777216, i);
        if (iE3 == -1 || iE4 == -1) {
            this.h = iE != -1 ? ln2.i(-1, iE) : ln2.i(-16777216, iE3);
            this.g = iE2 != -1 ? ln2.i(-1, iE2) : ln2.i(-16777216, iE4);
            this.f = true;
        } else {
            this.h = ln2.i(-16777216, iE3);
            this.g = ln2.i(-16777216, iE4);
            this.f = true;
        }
    }

    public final float[] b() {
        float[] fArr = this.i;
        if (fArr == null) {
            fArr = new float[3];
            this.i = fArr;
        }
        ln2.a(this.a, this.b, this.c, fArr);
        return this.i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && m3b.class == obj.getClass()) {
            m3b m3bVar = (m3b) obj;
            if (this.e == m3bVar.e && this.d == m3bVar.d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (this.d * 31) + this.e;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(m3b.class.getSimpleName());
        sb.append(" [RGB: #");
        sb.append(Integer.toHexString(this.d));
        sb.append("] [HSL: ");
        sb.append(Arrays.toString(b()));
        sb.append("] [Population: ");
        sb.append(this.e);
        sb.append("] [Title Text: #");
        a();
        sb.append(Integer.toHexString(this.g));
        sb.append("] [Body Text: #");
        a();
        sb.append(Integer.toHexString(this.h));
        sb.append(']');
        return sb.toString();
    }
}
