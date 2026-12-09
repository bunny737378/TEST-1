package defpackage;

import android.util.Base64;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.zip.GZIPInputStream;

/* JADX INFO: loaded from: classes3.dex */
public final class vpc {
    public final byte[] a;
    public final ByteBuffer b;
    public final int c;

    public vpc(byte[] bArr, ByteBuffer byteBuffer, int i) {
        this.a = bArr;
        this.b = byteBuffer;
        this.c = i;
    }

    public final String a() {
        String strEncodeToString = Base64.encodeToString(this.a, 11);
        strEncodeToString.getClass();
        return strEncodeToString;
    }

    public final byte[] b() {
        int i;
        upc upcVar;
        byte[] bArrJ;
        upc.Companion.getClass();
        upc[] upcVarArrValues = upc.values();
        int length = upcVarArrValues.length;
        int i2 = 0;
        while (true) {
            i = this.c;
            if (i2 >= length) {
                upcVar = null;
                break;
            }
            upcVar = upcVarArrValues[i2];
            if (upcVar.a() == i) {
                break;
            }
            i2++;
        }
        int i3 = upcVar == null ? -1 : spc.a[upcVar.ordinal()];
        if (i3 != -1) {
            ByteBuffer byteBuffer = this.b;
            if (i3 == 1) {
                ByteBuffer byteBufferDuplicate = byteBuffer.duplicate();
                byteBufferDuplicate.rewind();
                bArrJ = new byte[byteBufferDuplicate.remaining()];
                byteBufferDuplicate.get(bArrJ);
            } else if (i3 == 2) {
                ByteBuffer byteBufferDuplicate2 = byteBuffer.duplicate();
                byteBufferDuplicate2.rewind();
                byte[] bArr = new byte[byteBufferDuplicate2.remaining()];
                byteBufferDuplicate2.get(bArr);
                try {
                    GZIPInputStream gZIPInputStream = new GZIPInputStream(new ByteArrayInputStream(bArr));
                    try {
                        bArrJ = tl8.J(gZIPInputStream);
                        gZIPInputStream.close();
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            nal.g(gZIPInputStream, th);
                            throw th2;
                        }
                    }
                } catch (IOException e) {
                    throw new rpc("Failed to gzip-decode element.", e);
                }
            } else if (i3 != 3 && i3 != 4) {
                qp3.c();
                return null;
            }
            byte[] bArrDigest = MessageDigest.getInstance("SHA-256").digest(bArrJ);
            bArrDigest.getClass();
            if (Arrays.equals(Arrays.copyOf(bArrDigest, 24), this.a)) {
                return bArrJ;
            }
            throw new rpc("RC element checksum verification failed.", null);
        }
        throw new rpc("Unsupported content encoding id " + i + '.', null);
    }
}
