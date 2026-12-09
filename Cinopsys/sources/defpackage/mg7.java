package defpackage;

import android.graphics.Matrix;
import android.graphics.Path;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class mg7 implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ int t;
    public final /* synthetic */ int u;
    public final /* synthetic */ Object v;

    public /* synthetic */ mg7(byte b, int i, int i2, Object obj) {
        this.q = b;
        this.v = obj;
        this.t = i;
        this.u = i2;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        woi woiVar = woi.a;
        int i = this.u;
        int i2 = this.t;
        Object obj2 = this.v;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj2;
                kib kibVar = (kib) obj;
                kibVar.getClass();
                int size = arrayList.size();
                int i3 = 0;
                int i4 = 0;
                while (i4 < size) {
                    Object obj3 = arrayList.get(i4);
                    i4++;
                    int i5 = i3 + 1;
                    if (i3 < 0) {
                        bn1.b0();
                        throw null;
                    }
                    lib libVar = (lib) obj3;
                    if (i3 == 0) {
                        kib.m(kibVar, libVar, 0, 0);
                    } else {
                        int i6 = i3 - 1;
                        kib.m(kibVar, libVar, (i2 + 20) * ((i6 % 3) + 2), (i + 20) * (i6 / 3));
                    }
                    i3 = i5;
                }
                return woiVar;
            default:
                ew ewVar = (ew) obj2;
                o3b o3bVar = (o3b) obj;
                zv zvVar = o3bVar.a;
                int iC = o3bVar.c(i2);
                int iC2 = o3bVar.c(i);
                s4h s4hVar = zvVar.d;
                CharSequence charSequence = zvVar.e;
                if (iC < 0 || iC > iC2 || iC2 > charSequence.length()) {
                    int length = charSequence.length();
                    StringBuilder sbS = cg5.s(iC, iC2, "start(", ") or end(", ") is out of range [0..");
                    sbS.append(length);
                    sbS.append("], or start > end!");
                    k17.a(sbS.toString());
                }
                Path path = new Path();
                if (zvVar.g) {
                    float fH = s4hVar.h(iC, false);
                    float fH2 = s4hVar.h(iC2, false);
                    path.addRect(Math.min(fH, fH2), zvVar.f(0), Math.max(fH, fH2), zvVar.d(0), Path.Direction.CW);
                } else {
                    s4hVar.f.getSelectionPath(iC, iC2, path);
                    int i7 = s4hVar.h;
                    if (i7 != 0 && !path.isEmpty()) {
                        path.offset(0.0f, i7);
                    }
                }
                long jFloatToRawIntBits = ((long) Float.floatToRawIntBits(o3bVar.f)) & 4294967295L;
                Matrix matrix = new Matrix();
                matrix.setTranslate(Float.intBitsToFloat((int) (jFloatToRawIntBits >> 32)), Float.intBitsToFloat((int) (jFloatToRawIntBits & 4294967295L)));
                path.transform(matrix);
                ewVar.a.addPath(path, 0.0f, 0.0f);
                return woiVar;
        }
    }
}
