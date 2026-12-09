package defpackage;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.lang.annotation.Annotation;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class bgc implements oka {
    public static final Charset e = Charset.forName("UTF-8");
    public static final na5 f;
    public static final na5 g;
    public static final pa7 h;
    public OutputStream a;
    public final HashMap b;
    public final HashMap c;
    public final cgc d = new cgc(this);

    static {
        tj0 tj0Var = new tj0(1);
        HashMap map = new HashMap();
        map.put(vfc.class, tj0Var);
        f = new na5("key", Collections.unmodifiableMap(new HashMap(map)));
        tj0 tj0Var2 = new tj0(2);
        HashMap map2 = new HashMap();
        map2.put(vfc.class, tj0Var2);
        g = new na5("value", Collections.unmodifiableMap(new HashMap(map2)));
        h = new pa7((byte) 1);
    }

    public bgc(ByteArrayOutputStream byteArrayOutputStream, HashMap map, HashMap map2) {
        this.a = byteArrayOutputStream;
        this.b = map;
        this.c = map2;
    }

    public static int k(na5 na5Var) {
        vfc vfcVar = (vfc) ((Annotation) na5Var.b.get(vfc.class));
        if (vfcVar != null) {
            return vfcVar.tag();
        }
        throw new cq4("Field has no @Protobuf config");
    }

    @Override // defpackage.oka
    public final oka a(na5 na5Var, Object obj) {
        i(na5Var, obj, true);
        return this;
    }

    public final void b(na5 na5Var, double d, boolean z) throws IOException {
        if (z && d == 0.0d) {
            return;
        }
        l((k(na5Var) << 3) | 1);
        this.a.write(ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putDouble(d).array());
    }

    public final void c(na5 na5Var, int i, boolean z) {
        if (z && i == 0) {
            return;
        }
        vfc vfcVar = (vfc) ((Annotation) na5Var.b.get(vfc.class));
        if (vfcVar == null) {
            throw new cq4("Field has no @Protobuf config");
        }
        int iOrdinal = vfcVar.intEncoding().ordinal();
        if (iOrdinal == 0) {
            l(vfcVar.tag() << 3);
            l(i);
        } else if (iOrdinal == 1) {
            l(vfcVar.tag() << 3);
            l((i << 1) ^ (i >> 31));
        } else {
            if (iOrdinal != 2) {
                return;
            }
            l((vfcVar.tag() << 3) | 5);
            this.a.write(ByteBuffer.allocate(4).order(ByteOrder.LITTLE_ENDIAN).putInt(i).array());
        }
    }

    @Override // defpackage.oka
    public final oka d(na5 na5Var, boolean z) {
        c(na5Var, z ? 1 : 0, true);
        return this;
    }

    @Override // defpackage.oka
    public final oka e(na5 na5Var, int i) {
        c(na5Var, i, true);
        return this;
    }

    @Override // defpackage.oka
    public final oka f(na5 na5Var, double d) throws IOException {
        b(na5Var, d, true);
        return this;
    }

    @Override // defpackage.oka
    public final oka g(na5 na5Var, long j) throws IOException {
        h(na5Var, j, true);
        return this;
    }

    public final void h(na5 na5Var, long j, boolean z) throws IOException {
        if (z && j == 0) {
            return;
        }
        vfc vfcVar = (vfc) ((Annotation) na5Var.b.get(vfc.class));
        if (vfcVar == null) {
            throw new cq4("Field has no @Protobuf config");
        }
        int iOrdinal = vfcVar.intEncoding().ordinal();
        if (iOrdinal == 0) {
            l(vfcVar.tag() << 3);
            m(j);
        } else if (iOrdinal == 1) {
            l(vfcVar.tag() << 3);
            m((j << 1) ^ (j >> 63));
        } else {
            if (iOrdinal != 2) {
                return;
            }
            l((vfcVar.tag() << 3) | 1);
            this.a.write(ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putLong(j).array());
        }
    }

    public final void i(na5 na5Var, Object obj, boolean z) {
        if (obj != null) {
            if (obj instanceof CharSequence) {
                CharSequence charSequence = (CharSequence) obj;
                if (z && charSequence.length() == 0) {
                    return;
                }
                l((k(na5Var) << 3) | 2);
                byte[] bytes = charSequence.toString().getBytes(e);
                l(bytes.length);
                this.a.write(bytes);
                return;
            }
            if (obj instanceof Collection) {
                Iterator it = ((Collection) obj).iterator();
                while (it.hasNext()) {
                    i(na5Var, it.next(), false);
                }
                return;
            }
            if (obj instanceof Map) {
                Iterator it2 = ((Map) obj).entrySet().iterator();
                while (it2.hasNext()) {
                    j(h, na5Var, (Map.Entry) it2.next(), false);
                }
                return;
            }
            if (obj instanceof Double) {
                b(na5Var, ((Double) obj).doubleValue(), z);
                return;
            }
            if (obj instanceof Float) {
                float fFloatValue = ((Float) obj).floatValue();
                if (z && fFloatValue == 0.0f) {
                    return;
                }
                l((k(na5Var) << 3) | 5);
                this.a.write(ByteBuffer.allocate(4).order(ByteOrder.LITTLE_ENDIAN).putFloat(fFloatValue).array());
                return;
            }
            if (obj instanceof Number) {
                h(na5Var, ((Number) obj).longValue(), z);
                return;
            }
            if (obj instanceof Boolean) {
                c(na5Var, ((Boolean) obj).booleanValue() ? 1 : 0, z);
                return;
            }
            if (obj instanceof byte[]) {
                byte[] bArr = (byte[]) obj;
                if (z && bArr.length == 0) {
                    return;
                }
                l((k(na5Var) << 3) | 2);
                l(bArr.length);
                this.a.write(bArr);
                return;
            }
            nka nkaVar = (nka) this.b.get(obj.getClass());
            if (nkaVar != null) {
                j(nkaVar, na5Var, obj, z);
                return;
            }
            lwi lwiVar = (lwi) this.c.get(obj.getClass());
            if (lwiVar != null) {
                cgc cgcVar = this.d;
                cgcVar.a = false;
                cgcVar.c = na5Var;
                cgcVar.b = z;
                lwiVar.a(obj, cgcVar);
                return;
            }
            if (obj instanceof ne8) {
                c(na5Var, ((ne8) obj).a(), true);
            } else if (obj instanceof Enum) {
                c(na5Var, ((Enum) obj).ordinal(), true);
            } else {
                j(qgl.c, na5Var, obj, z);
            }
        }
    }

    public final void j(nka nkaVar, na5 na5Var, Object obj, boolean z) throws IOException {
        kq7 kq7Var = new kq7();
        kq7Var.q = 0L;
        try {
            OutputStream outputStream = this.a;
            this.a = kq7Var;
            try {
                nkaVar.a(obj, this);
                this.a = outputStream;
                long j = kq7Var.q;
                kq7Var.close();
                if (z && j == 0) {
                    return;
                }
                l((k(na5Var) << 3) | 2);
                m(j);
                nkaVar.a(obj, this);
            } catch (Throwable th) {
                this.a = outputStream;
                throw th;
            }
        } catch (Throwable th2) {
            try {
                kq7Var.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    public final void l(int i) throws IOException {
        while (true) {
            long j = i & (-128);
            OutputStream outputStream = this.a;
            if (j == 0) {
                outputStream.write(i & 127);
                return;
            } else {
                outputStream.write((i & 127) | 128);
                i >>>= 7;
            }
        }
    }

    public final void m(long j) throws IOException {
        while (true) {
            long j2 = (-128) & j;
            OutputStream outputStream = this.a;
            if (j2 == 0) {
                outputStream.write(((int) j) & 127);
                return;
            } else {
                outputStream.write((((int) j) & 127) | 128);
                j >>>= 7;
            }
        }
    }
}
