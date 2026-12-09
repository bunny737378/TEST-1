package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class lod {
    public final ArrayList a;
    public final ArrayList b;
    public final fsf c;
    public final ArrayList d;

    public lod(ArrayList arrayList, ArrayList arrayList2, fsf fsfVar, ArrayList arrayList3) {
        this.a = arrayList;
        this.b = arrayList2;
        this.c = fsfVar;
        this.d = arrayList3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || lod.class != obj.getClass()) {
            return false;
        }
        lod lodVar = (lod) obj;
        return this.a.equals(lodVar.a) && this.b.equals(lodVar.b) && e77.i(this.c, lodVar.c) && this.d.equals(lodVar.d);
    }

    public final int hashCode() {
        return (this.d.hashCode() * 31) + (this.c.hashCode() * 31) + (this.b.hashCode() * 31) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "SceneState(entries=" + this.a + ", overlayScenes=" + this.b + ", currentScene=" + this.c + ", previousScenes=" + this.d + ")";
    }
}
