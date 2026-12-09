package defpackage;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes2.dex */
public final class s05 extends o05 {
    public s05(InputStream inputStream) {
        super(inputStream);
        if (inputStream.markSupported()) {
            this.q.mark(Integer.MAX_VALUE);
        } else {
            ds.i("Cannot create SeekableByteOrderedDataInputStream with stream that does not support mark/reset");
            throw null;
        }
    }

    public final void g(long j) throws IOException {
        int i = this.t;
        if (i > j) {
            this.t = 0;
            this.q.reset();
        } else {
            j -= (long) i;
        }
        c((int) j);
    }

    public s05(byte[] bArr) {
        super(bArr);
        this.q.mark(Integer.MAX_VALUE);
    }
}
