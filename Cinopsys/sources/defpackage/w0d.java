package defpackage;

import android.graphics.Shader;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class w0d implements yid {
    public final HashMap a = new HashMap();
    public final HashMap b = new HashMap();
    public final HashMap c = new HashMap();
    public final HashMap d = new HashMap();

    @Override // defpackage.yid
    public final void a(String str, float f, float f2, float f3, float f4) {
        float[] fArrF = f(4, str);
        fArrF[0] = f;
        fArrF[1] = f2;
        fArrF[2] = f3;
        fArrF[3] = f4;
    }

    @Override // defpackage.yid
    public final void b(String str, Shader shader) {
        shader.getClass();
        this.d.put(str, shader);
    }

    @Override // defpackage.yid
    public final void c(String str, float f, float f2) {
        float[] fArrF = f(2, str);
        fArrF[0] = f;
        fArrF[1] = f2;
    }

    @Override // defpackage.yid
    public final void d(float f, String str) {
        f(1, str)[0] = f;
    }

    @Override // defpackage.yid
    public final void e(String str, long j) {
        HashMap map = this.c;
        Object v0dVar = map.get(str);
        if (v0dVar == null) {
            v0dVar = new v0d();
            map.put(str, v0dVar);
        }
        ((v0d) v0dVar).a = zid.d(j);
    }

    public final float[] f(int i, String str) {
        HashMap map = this.b;
        float[] fArr = (float[]) map.get(str);
        if (fArr != null && fArr.length == i) {
            return fArr;
        }
        float[] fArr2 = new float[i];
        map.put(str, fArr2);
        return fArr2;
    }
}
