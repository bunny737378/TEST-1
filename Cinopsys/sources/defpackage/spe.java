package defpackage;

import android.graphics.RenderEffect;
import android.graphics.RuntimeShader;
import android.graphics.Shader;
import android.os.Trace;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class spe {
    public final RuntimeShader a;
    public final HashSet b;
    public final HashMap c;
    public final HashSet d;
    public final HashMap e;
    public final HashSet f;

    public spe(String str) {
        Trace.beginSection("HazeRuntimeShader.construct");
        try {
            n81.c();
            RuntimeShader runtimeShaderA = n81.a(str);
            Trace.endSection();
            this.a = runtimeShaderA;
            this.b = new HashSet();
            this.c = new HashMap();
            this.d = new HashSet();
            this.e = new HashMap();
            this.f = new HashSet();
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }

    public final synchronized RenderEffect a(w0d w0dVar, String[] strArr, RenderEffect[] renderEffectArr) {
        RenderEffect renderEffectA;
        try {
            Iterator it = this.b.iterator();
            it.getClass();
            while (it.hasNext()) {
                Object next = it.next();
                next.getClass();
                String str = (String) next;
                if (!w0dVar.a.containsKey(str)) {
                    this.a.setIntUniform(str, 0);
                }
            }
            for (Map.Entry entry : this.c.entrySet()) {
                String str2 = (String) entry.getKey();
                int iIntValue = ((Number) entry.getValue()).intValue();
                if (!w0dVar.b.containsKey(str2)) {
                    RuntimeShader runtimeShader = this.a;
                    HashMap map = this.e;
                    Integer numValueOf = Integer.valueOf(iIntValue);
                    Object obj = map.get(numValueOf);
                    if (obj == null) {
                        obj = new float[iIntValue];
                        map.put(numValueOf, obj);
                    }
                    runtimeShader.setFloatUniform(str2, (float[]) obj);
                }
            }
            Iterator it2 = this.d.iterator();
            it2.getClass();
            while (it2.hasNext()) {
                Object next2 = it2.next();
                next2.getClass();
                String str3 = (String) next2;
                if (!w0dVar.c.containsKey(str3)) {
                    this.a.setColorUniform(str3, 0);
                }
            }
            for (Map.Entry entry2 : w0dVar.a.entrySet()) {
                String str4 = (String) entry2.getKey();
                this.a.setIntUniform(str4, ((Number) entry2.getValue()).intValue());
                this.b.add(str4);
            }
            for (Map.Entry entry3 : w0dVar.b.entrySet()) {
                String str5 = (String) entry3.getKey();
                float[] fArr = (float[]) entry3.getValue();
                this.a.setFloatUniform(str5, fArr);
                this.c.put(str5, Integer.valueOf(fArr.length));
            }
            for (Map.Entry entry4 : w0dVar.c.entrySet()) {
                String str6 = (String) entry4.getKey();
                this.a.setColorUniform(str6, ((v0d) entry4.getValue()).a);
                this.d.add(str6);
            }
            for (Map.Entry entry5 : w0dVar.d.entrySet()) {
                String str7 = (String) entry5.getKey();
                this.a.setInputShader(str7, (Shader) entry5.getValue());
                this.f.add(str7);
            }
            try {
                renderEffectA = zid.a(this.a, strArr, renderEffectArr);
                Iterator it3 = this.f.iterator();
                it3.getClass();
                while (it3.hasNext()) {
                    Object next3 = it3.next();
                    next3.getClass();
                    this.a.setInputShader((String) next3, (Shader) zid.a.getValue());
                }
            } catch (Throwable th) {
                Iterator it4 = this.f.iterator();
                it4.getClass();
                while (it4.hasNext()) {
                    Object next4 = it4.next();
                    next4.getClass();
                    this.a.setInputShader((String) next4, (Shader) zid.a.getValue());
                }
                throw th;
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return renderEffectA;
    }
}
