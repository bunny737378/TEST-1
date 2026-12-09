package defpackage;

import java.util.AbstractMap;
import java.util.Iterator;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public final class gvf implements Iterator {
    public final /* synthetic */ byte q;
    public int t;
    public final /* synthetic */ Object u;

    public /* synthetic */ gvf(opk opkVar) {
        this.q = (byte) 3;
        Objects.requireNonNull(opkVar);
        this.u = opkVar;
        this.t = -1;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        byte b = this.q;
        Object obj = this.u;
        switch (b) {
            case 0:
                hvf hvfVar = (hvf) obj;
                int i = hvf.x;
                hvfVar.d();
                return this.t + 1 < hvfVar.t;
            case 1:
                ivf ivfVar = (ivf) obj;
                int i2 = ivf.x;
                ivfVar.d();
                return this.t + 1 < ivfVar.t;
            case 2:
                return this.t < ((fnk) obj).s();
            default:
                opk opkVar = (opk) obj;
                opkVar.c();
                return this.t + 1 < opkVar.t;
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        byte b = this.q;
        Object obj = this.u;
        switch (b) {
            case 0:
                hvf hvfVar = (hvf) obj;
                int i = hvf.x;
                hvfVar.d();
                if (hasNext()) {
                    Object[] objArr = hvfVar.q;
                    int i2 = this.t + 1;
                    this.t = i2;
                    if (objArr[i2] != null) {
                        w46.o();
                    }
                } else {
                    w46.b();
                }
                return null;
            case 1:
                ivf ivfVar = (ivf) obj;
                int i3 = ivf.x;
                ivfVar.d();
                if (hasNext()) {
                    Object[] objArr2 = ivfVar.q;
                    int i4 = this.t + 1;
                    this.t = i4;
                    if (objArr2[i4] != null) {
                        w46.o();
                    }
                } else {
                    w46.b();
                }
                return null;
            case 2:
                fnk fnkVar = (fnk) obj;
                int i5 = this.t;
                int iS = fnkVar.s();
                int i6 = this.t;
                if (i5 < iS) {
                    this.t = i6 + 1;
                    return fnkVar.t(i6);
                }
                vbd.m(bjb.s(new StringBuilder(String.valueOf(i6).length() + 21), "Out of bounds index: ", i6));
                return null;
            default:
                opk opkVar = (opk) obj;
                opkVar.c();
                if (!hasNext()) {
                    w46.b();
                    return null;
                }
                int i7 = this.t + 1;
                this.t = i7;
                return (npk) opkVar.q[i7];
        }
    }

    public gvf(fnk fnkVar) {
        this.q = (byte) 2;
        this.u = fnkVar;
        this.t = 0;
    }

    public /* synthetic */ gvf(AbstractMap abstractMap, byte b) {
        this.q = b;
        this.u = abstractMap;
        this.t = -1;
    }
}
