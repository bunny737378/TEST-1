package defpackage;

import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class isk implements Iterator {
    public final /* synthetic */ byte q;
    public int t = 0;
    public final /* synthetic */ lsk u;

    public /* synthetic */ isk(lsk lskVar, byte b) {
        this.q = b;
        this.u = lskVar;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        byte b = this.q;
        lsk lskVar = this.u;
        switch (b) {
            case 0:
                return this.t < lskVar.q.length();
            default:
                return this.t < lskVar.q.length();
        }
    }

    @Override // java.util.Iterator
    public final /* synthetic */ Object next() {
        byte b = this.q;
        lsk lskVar = this.u;
        switch (b) {
            case 0:
                String str = lskVar.q;
                int i = this.t;
                if (i < str.length()) {
                    this.t = i + 1;
                    return new lsk(String.valueOf(i));
                }
                w46.b();
                return null;
            default:
                String str2 = lskVar.q;
                int i2 = this.t;
                if (i2 < str2.length()) {
                    this.t = i2 + 1;
                    return new lsk(String.valueOf(str2.charAt(i2)));
                }
                w46.b();
                return null;
        }
    }
}
