package defpackage;

import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class s2g implements Iterator {
    public String t;
    public final String u;
    public final a52 v;
    public final boolean w;
    public int y;
    public final /* synthetic */ z42 z;
    public int q = 2;
    public int x = 0;

    public s2g(t2g t2gVar, String str, z42 z42Var) {
        this.z = z42Var;
        this.v = t2gVar.a;
        this.w = t2gVar.b;
        this.y = t2gVar.c;
        this.u = str;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        String string;
        int i;
        qgl.C(this.q != 4);
        int iE = lra.E(this.q);
        if (iE == 0) {
            return true;
        }
        if (iE != 2) {
            this.q = 4;
            int i2 = this.x;
            while (true) {
                int length = this.x;
                if (length == -1) {
                    this.q = 3;
                    string = null;
                    break;
                }
                String str = this.u;
                int length2 = str.length();
                qgl.z(length, length2);
                while (true) {
                    if (length >= length2) {
                        length = -1;
                        break;
                    }
                    if (str.charAt(length) == this.z.e) {
                        break;
                    }
                    length++;
                }
                if (length == -1) {
                    length = str.length();
                    this.x = -1;
                    i = -1;
                } else {
                    i = length + 1;
                    this.x = i;
                }
                if (i == i2) {
                    int i3 = i + 1;
                    this.x = i3;
                    if (i3 > str.length()) {
                        this.x = -1;
                    }
                } else {
                    a52 a52Var = this.v;
                    if (i2 < length) {
                        str.charAt(i2);
                        a52Var.getClass();
                        str.charAt(length - 1);
                        a52Var.getClass();
                    }
                    if (!this.w || i2 != length) {
                        int i4 = this.y;
                        if (i4 == 1) {
                            length = str.length();
                            this.x = -1;
                            if (length > i2) {
                                str.charAt(length - 1);
                                a52Var.getClass();
                            }
                        } else {
                            this.y = i4 - 1;
                        }
                        string = str.subSequence(i2, length).toString();
                        break;
                    }
                    i2 = this.x;
                }
            }
            this.t = string;
            if (this.q != 3) {
                this.q = 1;
                return true;
            }
        }
        return false;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            w46.b();
            return null;
        }
        this.q = 2;
        String str = this.t;
        this.t = null;
        return str;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
