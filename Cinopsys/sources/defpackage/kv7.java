package defpackage;

import java.io.BufferedReader;
import java.io.IOException;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public final class kv7 implements Iterator, zc7 {
    public String q;
    public boolean t;
    public final /* synthetic */ lv7 u;

    public kv7(lv7 lv7Var) {
        this.u = lv7Var;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() throws IOException {
        String line = this.q;
        if (line == null && !this.t) {
            line = ((BufferedReader) this.u.b).readLine();
            this.q = line;
            if (line == null) {
                this.t = true;
            }
        }
        return line != null;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            w46.b();
            return null;
        }
        String str = this.q;
        this.q = null;
        str.getClass();
        return str;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
