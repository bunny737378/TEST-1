package defpackage;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.util.Log;
import com.cinopsys.movieshows.data.worker.BackgroundSyncWorker;
import java.io.FileInputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class xe8 implements xb3, vw2, rcd, zdg, q9e, fzf, vh2, djd, de0, ge0 {
    public static xe8 t;
    public final /* synthetic */ byte q;
    public static final rg1 u = new rg1(-1.0f, -1.0f);
    public static final rg1 v = new rg1(0.0f, -1.0f);
    public static final rg1 w = new rg1(1.0f, -1.0f);
    public static final rg1 x = new rg1(-1.0f, 0.0f);
    public static final rg1 y = new rg1(0.0f, 0.0f);
    public static final rg1 z = new rg1(1.0f, 0.0f);
    public static final rg1 A = new rg1(-1.0f, 1.0f);
    public static final rg1 B = new rg1(0.0f, 1.0f);
    public static final rg1 C = new rg1(1.0f, 1.0f);
    public static final qg1 D = new qg1(-1.0f);
    public static final qg1 E = new qg1(0.0f);
    public static final qg1 F = new qg1(1.0f);
    public static final pg1 G = new pg1(-1.0f);
    public static final pg1 H = new pg1(0.0f);
    public static final pg1 I = new pg1(1.0f);
    public static final /* synthetic */ xe8 J = new xe8(2);
    public static final gs1 K = new gs1(null);
    public static final /* synthetic */ xe8 L = new xe8(3);
    public static final xe8 M = new xe8(4);
    public static final xe8 N = new xe8(5);
    public static final xe8 O = new xe8(6);
    public static final xe8 P = new xe8(7);
    public static final /* synthetic */ xe8 Q = new xe8(9);
    public static final xe8 R = new xe8(10);
    public static final /* synthetic */ xe8 S = new xe8(11);
    public static final xe8 T = new xe8(12);
    public static final xe8 U = new xe8(13);
    public static final xe8 V = new xe8(14);
    public static final xe8 W = new xe8(15);
    public static final xe8 X = new xe8(16);
    public static final xe8 Y = new xe8(17);
    public static final xe8 Z = new xe8(18);
    public static final xe8 a0 = new xe8(19);
    public static final xe8 b0 = new xe8(20);

    public /* synthetic */ xe8(byte b) {
        this.q = b;
    }

    public static String A(boolean z2) {
        String str;
        String str2;
        if (z2) {
            str = ", vec4 w";
            str2 = "\n      if (dot(memberStandaloneWeights, vec4(1.0)) <= 0.0) return result;\n      vec4 shares = w * memberStandaloneWeights;\n      vec2 blended = result;\n      for (int i = 0; i < 4; i++) {\n        if (float(i) >= memberCount) break;\n        if (shares[i] <= 0.0) continue;\n        vec4 rect = memberRects[i];\n        vec2 size = memberLayoutRects[i].zw;\n        vec2 scale = rect.zw / size;\n        vec2 local = clamp((p - rect.xy) / scale, vec2(0.0), size);\n        vec4 radii = memberRadii[i] / min(scale.x, scale.y);\n        float height = refractionHeight;\n        float field = opticalFieldWeight(size, height);\n        vec2 standalone;\n        if (surfaceProfile == 1) {\n          float sd = sdRoundedRect(local, size, radii);\n          float distance = opticalDistance(local, sd, field, size, height);\n          float slope = 2.0 * (1.0 - smootherstep(clamp(distance / max(height, 0.0001), 0.0, 1.0)));\n          standalone = rectOpticalGradient(local, size, radii, height, field) * slope;\n        } else {\n          vec2 dx = vec2(sampleStep, 0.0);\n          vec2 dy = vec2(0.0, sampleStep);\n          standalone = vec2(\n            rectSurfaceHeight(clamp(local + dx, vec2(0.0), size), size, radii, height, field) -\n              rectSurfaceHeight(clamp(local - dx, vec2(0.0), size), size, radii, height, field),\n            rectSurfaceHeight(clamp(local + dy, vec2(0.0), size), size, radii, height, field) -\n              rectSurfaceHeight(clamp(local - dy, vec2(0.0), size), size, radii, height, field)\n          ) * (0.5 / max(sampleStep, 0.0001));\n        }\n        blended += shares[i] * (standalone - result);\n      }\n      return blended;\n      ";
        } else {
            str = "";
            str2 = "return result;";
        }
        return bjb.q("\n    vec2 surfaceGradient(vec2 localCoord, float fieldWeight) {\n      float left = surfaceHeight(\n        clampMaterial(localCoord - vec2(sampleStep, 0.0)),\n        fieldWeight\n      );\n      float right = surfaceHeight(\n        clampMaterial(localCoord + vec2(sampleStep, 0.0)),\n        fieldWeight\n      );\n      float up = surfaceHeight(\n        clampMaterial(localCoord - vec2(0.0, sampleStep)),\n        fieldWeight\n      );\n      float down = surfaceHeight(\n        clampMaterial(localCoord + vec2(0.0, sampleStep)),\n        fieldWeight\n      );\n      return vec2(right - left, down - up) * (0.5 / max(sampleStep, 0.0001));\n    }\n\n    vec2 mergedSurfaceLightingGradient(vec2 localCoord, float sd, float fieldWeight) {\n      if (surfaceProfile == 1) {\n        float refractionZone = max(refractionHeight, 0.0001);\n        float opticalDistance = opticalDistanceFromSignedDistance(localCoord, sd, fieldWeight);\n        float t = clamp(opticalDistance / refractionZone, 0.0, 1.0);\n        float lightingSlope = 2.0 * (1.0 - smootherstep(t));\n        return opticalSurfaceGradient(localCoord, fieldWeight) * lightingSlope;\n      }\n      return surfaceGradient(localCoord, fieldWeight);\n    }\n\n    vec2 surfaceLightingGradient(vec2 p, float sd, float weight", str, ") {\n      vec2 result = mergedSurfaceLightingGradient(p, sd, weight);\n      ", str2, "\n    }\n\n    vec3 unpremultiply(vec4 color) {\n      return color.a > 0.0001 ? color.rgb / color.a : vec3(0.0);\n    }\n\n    vec3 applyAmbient(vec3 color, float ambient) {\n      // Bound generated SDR highlights before coverage/alpha, while preserving the existing\n      // response of colour-managed tints with legitimate extended-range components.\n      bool inputIsSdr = min(color.r, min(color.g, color.b)) >= 0.0 &&\n        max(color.r, max(color.g, color.b)) <= 1.0;\n      vec3 litColor = color * ambient;\n      return inputIsSdr ? clamp(litColor, 0.0, 1.0) : litColor;\n    }\n\n    vec4 premultiply(vec3 color, float alpha) {\n      return vec4(color * alpha, alpha);\n    }\n\n    float luma(vec3 color) {\n      return dot(color, vec3(0.299, 0.587, 0.114));\n    }\n\n    vec3 sampleChromaSimple(\n      vec2 coord,\n      vec2 chromaOffset,\n      vec4 centerSample\n    ) {\n      if (length(chromaOffset) < 0.0001) return unpremultiply(centerSample);\n      vec3 forward = unpremultiply(sampleDepth(coord + chromaOffset));\n      vec3 backward = unpremultiply(sampleDepth(coord - chromaOffset));\n      vec3 centerStraight = unpremultiply(centerSample);\n      return vec3(forward.r, centerStraight.g, backward.b);\n    }\n\n    vec3 sampleChromaFull(\n      vec2 coord,\n      vec2 chromaOffset,\n      vec4 centerSample\n    ) {\n      if (length(chromaOffset) < 0.0001) return unpremultiply(centerSample);\n      vec3 red = unpremultiply(sampleDepth(coord + chromaOffset));\n      vec3 orange =\n        unpremultiply(sampleDepth(coord + chromaOffset * (2.0 / 3.0)));\n      vec3 yellow =\n        unpremultiply(sampleDepth(coord + chromaOffset * (1.0 / 3.0)));\n      vec3 green = unpremultiply(centerSample);\n      vec3 cyan =\n        unpremultiply(sampleDepth(coord - chromaOffset * (1.0 / 3.0)));\n      vec3 blue =\n        unpremultiply(sampleDepth(coord - chromaOffset * (2.0 / 3.0)));\n      vec3 purple = unpremultiply(sampleDepth(coord - chromaOffset));\n      return vec3(\n        red.r / 3.5 + orange.r / 3.5 + yellow.r / 3.5 + purple.r / 7.0,\n        orange.g / 7.0 + yellow.g / 3.5 + green.g / 3.5 + cyan.g / 3.5,\n        cyan.b / 3.0 + blue.b / 3.0 + purple.b / 3.0\n      );\n    }\n\n    vec3 sampleChroma(\n      vec2 coord,\n      vec2 chromaOffset,\n      vec4 centerSample\n    ) {\n      if (chromaticAberrationMode == 1) {\n        return sampleChromaFull(coord, chromaOffset, centerSample);\n      }\n      return sampleChromaSimple(coord, chromaOffset, centerSample);\n    }\n\n    vec3 computeContentNormal(vec2 coord, vec4 centerSample) {\n      float center = luma(unpremultiply(centerSample));\n      float right = luma(\n        unpremultiply(sampleDepth(coord + vec2(sampleStep, 0.0)))\n      );\n      float down = luma(\n        unpremultiply(sampleDepth(coord + vec2(0.0, sampleStep)))\n      );\n      vec2 gradient =\n        vec2(right - center, down - center) / max(sampleStep, 0.0001);\n      return normalize(vec3(gradient, 1.0));\n    }\n\n    vec3 applyColorGrading(vec3 color, float appliedWhitePoint) {\n      if (chromaMultiplier != 1.0) {\n        vec3 linearColor = toLinearSrgb(color);\n        float luminance = dot(linearColor, vec3(0.2126, 0.7152, 0.0722));\n        float chromaScale = chromaMultiplier;\n        if (chromaMultiplier > 1.0) {\n          bool sourceIsInSrgbGamut =\n            min(linearColor.r, min(linearColor.g, linearColor.b)) >= 0.0 &&\n              max(linearColor.r, max(linearColor.g, linearColor.b)) <= 1.0;\n          if (sourceIsInSrgbGamut) {\n            vec3 delta = linearColor - vec3(luminance);\n            if (delta.r > 0.0) chromaScale = min(chromaScale, (1.0 - luminance) / delta.r);\n            if (delta.r < 0.0) chromaScale = min(chromaScale, -luminance / delta.r);\n            if (delta.g > 0.0) chromaScale = min(chromaScale, (1.0 - luminance) / delta.g);\n            if (delta.g < 0.0) chromaScale = min(chromaScale, -luminance / delta.g);\n            if (delta.b > 0.0) chromaScale = min(chromaScale, (1.0 - luminance) / delta.b);\n            if (delta.b < 0.0) chromaScale = min(chromaScale, -luminance / delta.b);\n            chromaScale = max(1.0, chromaScale);\n          } else {\n            chromaScale = 1.0;\n          }\n        }\n        color = fromLinearSrgb(mix(vec3(luminance), linearColor, chromaScale));\n      }\n      if (appliedWhitePoint != 0.0) {\n        vec3 target = appliedWhitePoint > 0.0 ? vec3(1.0) : vec3(0.0);\n        color = mix(color, target, abs(appliedWhitePoint));\n      }\n      if (contrast != 0.0) {\n        color = clamp((color - 0.5) * (1.0 + contrast) + 0.5, 0.0, 1.0);\n      }\n      return color;\n    }\n  ");
    }

    public static void B(Context context) {
        mcb mcbVar = new mcb(BackgroundSyncWorker.class, 1L, TimeUnit.HOURS);
        mcbVar.c.j = v();
        ncb ncbVar = (ncb) ((mcb) ((mcb) mcbVar.g(15L, TimeUnit.MINUTES)).a("cinopsys_bg_sync")).b();
        gck gckVarE = gck.e(context);
        gckVarE.getClass();
        gckVarE.c("cinopsys_bg_sync_periodic", x05.q, ncbVar);
    }

    public static String C(String str, boolean z2) {
        String str2;
        String str3;
        if (z2) {
            str2 = "shapeSd(";
            str3 = ")";
        } else {
            str2 = "sdRoundedRect(";
            str3 = ", materialSize, cornerRadii)";
        }
        return lra.p(str2, str, str3);
    }

    public static String D(boolean z2) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        String str10 = "";
        if (z2) {
            str = "shapeSd(p)";
            str2 = "shapeGradient(p)";
            str5 = "vec2 shapeRefractionGradient(vec2 localCoord) {\n      return shapeGradientOver(localCoord, max(sampleStep, edgeRefractionWidth * 0.5));\n    }\n\n    // 1 where the glass is at least a refraction width deep along the inward normal, falling to 0\n    // where a thin bridge would carry the sample across to its opposite edge.\n    float shapeThicknessWeight(vec2 localCoord, vec2 gradient) {\n      float width = max(edgeRefractionWidth, 0.0001);\n      vec2 inward = -safeNormalize(gradient, vec2(0.0));\n      float depthAhead = -shapeSd(localCoord + inward * width);\n      return smootherstep(clamp(depthAhead / width, 0.0, 1.0));\n    }\n\n    ";
            str6 = ",\n      vec4 w";
            str3 = "mergedField ? mergeMaxDisplacement(w) : min(size.x, size.y) * 0.5";
            str4 = "vec2 gradient;\n        if (mergedField) {\n          gradient = shapeRefractionGradient(localCoord);\n          magnitude *= shapeThicknessWeight(localCoord, gradient);\n        } else {\n          gradient = edgeRefractionGradient(localCoord, size, radii);\n        }\n        ";
            str7 = "mergedField ? shapeGradient(localCoord) :";
        } else {
            str = "sdRoundedRect(p, materialSize, cornerRadii)";
            str2 = "rectOpticalGradient(p, materialSize, cornerRadii, refractionHeight, weight)";
            str3 = "min(size.x, size.y) * 0.5";
            str4 = "vec2 gradient = edgeRefractionGradient(localCoord, size, radii);\n        ";
            str5 = "";
            str6 = str5;
            str7 = str6;
        }
        if (z2) {
            str8 = "\n      sampleDisplacement = mergedResult;\n      if (dot(memberStandaloneWeights, vec4(1.0)) <= 0.0) return mergedResult;\n      vec4 shares = w * memberStandaloneWeights;\n      vec2 result = mergedResult;\n      for (int i = 0; i < 4; i++) {\n        if (float(i) >= memberCount) break;\n        if (shares[i] <= 0.0) continue;\n        vec4 rect = memberRects[i];\n        vec2 size = memberLayoutRects[i].zw;\n        vec2 scale = rect.zw / size;\n        // Continue each standalone profile from its boundary into the emerging bridge.\n        vec2 local = clamp((p - rect.xy) / scale, vec2(0.0), size);\n        vec4 radii = memberRadii[i] / min(scale.x, scale.y);\n        float field = opticalFieldWeight(size, refractionHeight);\n        float sd = sdRoundedRect(local, size, radii);\n        float optical = opticalDistance(local, sd, field, size, refractionHeight);\n        float height = surfaceHeightNormFromOpticalDistance(optical);\n        vec2 standalone = evaluateRefraction(\n          local, height, edgeRefractionWidth >= 0.0 ? max(-sd, 0.0) : optical,\n          multiplier, field, size, radii, refractionHeight, false, w\n        );\n        // Sampling reads through the press transform, so it keeps the unpressed displacement.\n        sampleDisplacement += shares[i] * (standalone - mergedResult);\n        // Coverage tests the pressed shape, where the press maps q + d(q) to p + scale * d(q).\n        result += shares[i] * (standalone * scale - mergedResult);\n      }\n      return result;\n      ";
            str9 = ", vec4 w, out vec2 sampleDisplacement";
            str10 = ", w";
        } else {
            str8 = "return mergedResult;";
            str9 = "";
        }
        StringBuilder sbT = tb2.t("\n    float circleMap(float x) {\n      return 1.0 - sqrt(max(0.0, 1.0 - x * x));\n    }\n\n    float squircleMap(float t) {\n      return 1.0 - smootherstep(t * sqrt(t));\n    }\n\n    float evaluateProfile(float t) {\n      float x = 1.0 - clamp(t, 0.0, 1.0);\n      if (surfaceProfile == 1) {\n        return squircleMap(t);\n      } else if (surfaceProfile == 2) {\n        return -circleMap(x);\n      } else if (surfaceProfile == 3) {\n        float convex = circleMap(x);\n        float concave = -circleMap(x);\n        float blend = smootherstep(clamp(t / 0.7, 0.0, 1.0));\n        return mix(convex, concave, blend);\n      }\n      return circleMap(x);\n    }\n\n    float opticalFieldWeight(vec2 size, float height) {\n      float shortestSide = max(min(size.x, size.y), 0.0001);\n      float aspectRatio = max(size.x, size.y) / shortestSide;\n      float elongation = smootherstep(clamp((aspectRatio - 1.5) / 1.5, 0.0, 1.0));\n      float overlap = smootherstep(clamp((height / (shortestSide * 0.5) - 0.75) / 0.25, 0.0, 1.0));\n      return elongation * overlap;\n    }\n\n    float opticalFieldWeight() { return opticalFieldWeight(materialSize, refractionHeight); }\n\n    vec2 normalizedMaterialCoord(vec2 localCoord, vec2 size) {\n      vec2 halfSize = max(size * 0.5, vec2(0.0001));\n      return (localCoord - halfSize) / halfSize;\n    }\n\n    float domeDistance(vec2 localCoord, vec2 size, float height) {\n      vec2 normalized = normalizedMaterialCoord(localCoord, size);\n      vec2 squared = normalized * normalized;\n      float radius = sqrt(clamp(squared.x + squared.y - squared.x * squared.y, 0.0, 1.0));\n      return max((1.0 - radius) * height, 0.0);\n    }\n\n    float opticalDistance(vec2 p, float sd, float weight, vec2 size, float height) {\n      float edge = max(-sd, 0.0);\n      if (weight <= 0.0) return edge;\n      return mix(edge, domeDistance(p, size, height), weight);\n    }\n\n    float opticalDistanceFromSignedDistance(vec2 p, float sd, float weight) {\n      return opticalDistance(p, sd, weight, materialSize, refractionHeight);\n    }\n\n    float surfaceHeightFromDistance(float distance, float height) {\n      float zone = max(height, 0.0001);\n      return evaluateProfile(clamp(distance / zone, 0.0, 1.0)) * zone;\n    }\n\n    float surfaceHeightFromOpticalDistance(float distance) {\n      return surfaceHeightFromDistance(distance, refractionHeight);\n    }\n\n    float rectSurfaceHeight(vec2 p, vec2 size, vec4 radii, float height, float weight) {\n      if (weight >= 1.0) return surfaceHeightFromDistance(domeDistance(p, size, height), height);\n      float sd = sdRoundedRect(p, size, radii);\n      return surfaceHeightFromDistance(opticalDistance(p, sd, weight, size, height), height);\n    }\n\n    float surfaceHeight(vec2 p, float weight) {\n      if (weight >= 1.0) return surfaceHeightFromOpticalDistance(domeDistance(p, materialSize, refractionHeight));\n      float sd = ", str, ";\n      return surfaceHeightFromOpticalDistance(opticalDistanceFromSignedDistance(p, sd, weight));\n    }\n\n    float surfaceHeightNormFromOpticalDistance(float distance) {\n      return clamp(surfaceHeightFromOpticalDistance(distance) / max(refractionHeight, 0.0001), -1.0, 1.0);\n    }\n\n    vec2 rectOpticalGradient(vec2 p, vec2 size, vec4 radii, float height, float weight) {\n      vec2 normalized = normalizedMaterialCoord(p, size);\n      vec2 squared = normalized * normalized;\n      vec2 dome = vec2(normalized.x * (1.0 - squared.y), normalized.y * (1.0 - squared.x));\n      if (weight >= 1.0) return dome;\n      vec2 boundary = gradSdRoundedRect(p, size, radii, max(height, 1.0));\n      return mix(boundary, dome, weight);\n    }\n\n    vec2 opticalSurfaceGradient(vec2 p, float weight) {\n      return ", str2, ";\n    }\n\n    float refractionFoldEnvelope(float opticalDistance, float height) {\n      float foldWidth = max(\n        edgeRefractionWidth >= 0.0 ? edgeRefractionWidth : height, sampleStep\n      );\n      float foldT = clamp(opticalDistance / foldWidth, 0.0, 1.0);\n      float foldRise = smootherstep(clamp(foldT / 0.2, 0.0, 1.0));\n      float foldFall = 1.0 - smootherstep(clamp((foldT - 0.25) / 0.35, 0.0, 1.0));\n      return foldRise * foldFall;\n    }\n\n    float foldedRefractionHeightNorm(float heightNorm, float opticalDistance, float height) {\n      if (refractionFoldStrength <= 0.0) return heightNorm;\n      float foldEnvelope = refractionFoldEnvelope(opticalDistance, height);\n      float foldWeight = clamp(refractionFoldStrength * foldEnvelope, 0.0, 1.0);\n      // Reverse the sampling derivative without reversing displacement through zero.\n      float foldDirection = edgeRefractionWidth < 0.0 && surfaceProfile == 2 ? -1.0 : 1.0;\n      float foldTarget = foldDirection * abs(heightNorm) * 0.02;\n      return mix(heightNorm, foldTarget, foldWeight);\n    }\n\n    vec2 edgeRefractionGradient(vec2 localCoord, vec2 size, vec4 customRadii) {\n      // The cap keeps the optical corner regions disjoint, allowing one analytic arc normal.\n      vec4 radii = min(customRadii * 1.5, vec4(min(size.x, size.y) * 0.5));\n      vec2 delta = vec2(0.0);\n      bool corner = false;\n      if (localCoord.x < radii.x && localCoord.y < radii.x) {\n        delta = localCoord - vec2(radii.x);\n        corner = true;\n      } else if (localCoord.x > size.x - radii.y && localCoord.y < radii.y) {\n        delta = localCoord - vec2(size.x - radii.y, radii.y);\n        corner = true;\n      } else if (localCoord.x > size.x - radii.z &&\n          localCoord.y > size.y - radii.z) {\n        delta = localCoord - vec2(size.x - radii.z, size.y - radii.z);\n        corner = true;\n      } else if (localCoord.x < radii.w && localCoord.y > size.y - radii.w) {\n        delta = localCoord - vec2(radii.w, size.y - radii.w);\n        corner = true;\n      }\n      float blendWidth = max(sampleStep * 0.5, 0.01);\n      if (!corner) return gradSdRectangle(localCoord, size, blendWidth);\n      float cornerDistance = length(delta);\n      float axisDistance = min(abs(delta.x), abs(delta.y));\n      if (axisDistance >= blendWidth) return delta / cornerDistance;\n      // Join the straight-edge field at both corner axes, including their undefined arc centre.\n      // Away from this one-sample transition the normal is the exact analytic radial direction.\n      float cornerWeight = smootherstep(clamp(axisDistance / blendWidth, 0.0, 1.0));\n      return mix(\n        gradSdRectangle(localCoord, size, blendWidth),\n        delta / max(cornerDistance, 0.0001),\n        cornerWeight\n      );\n    }\n\n    ");
        tb2.A(sbT, str5, "vec2 evaluateRefraction(\n      vec2 localCoord,\n      float heightNorm,\n      float opticalDistance,\n      float refractionMultiplier,\n      float fieldWeight,\n      vec2 size,\n      vec4 radii,\n      float height,\n      bool mergedField", str6, "\n    ) {\n      float effectiveRefractionStrength =\n        clamp(refractionStrength * refractionMultiplier, 0.0, 1.0);\n      if (edgeRefractionWidth >= 0.0) {\n        if (edgeRefractionWidth <= 0.0 || opticalDistance >= edgeRefractionWidth) return vec2(0.0);\n        float t = clamp(opticalDistance / edgeRefractionWidth, 0.0, 1.0);\n        float cutoff = max(1.0 - t * t, 0.0);\n        // Empirical Clear fit: rapid boundary decay with a smooth finite-width cutoff.\n        float profile = exp(-t / 0.225) * cutoff * cutoff;\n        float magnitude = foldedRefractionHeightNorm(profile, opticalDistance, height) * min(\n          effectiveRefractionStrength * refractionScale,\n          ");
        tb2.A(sbT, str3, "\n        );\n        ", str4, "\n        float gradientLength = length(gradient);\n        float centerFade = smootherstep(clamp(gradientLength / 0.5, 0.0, 1.0));\n        return -gradient / max(gradientLength, 0.0001) * centerFade * magnitude;\n      }\n      float effectiveHeightNorm =\n        foldedRefractionHeightNorm(heightNorm, opticalDistance, height);\n      float displacementMagnitude =\n        effectiveHeightNorm * effectiveRefractionStrength * refractionScale;\n      vec2 opticalGradient = ");
        tb2.A(sbT, str7, "\n        rectOpticalGradient(localCoord, size, radii, height, fieldWeight);\n      vec2 displacementGradient = opticalGradient;\n      if (fieldWeight < 1.0) {\n        float gradientLength = length(opticalGradient);\n        float centerFade = smootherstep(clamp(gradientLength / 0.5, 0.0, 1.0));\n        vec2 normalizedGradient =\n          opticalGradient / max(gradientLength, 0.0001) * centerFade;\n        displacementGradient = mix(normalizedGradient, opticalGradient, fieldWeight);\n      }\n      return -displacementGradient * displacementMagnitude;\n    }\n    vec2 refractionDisplacement(vec2 p, float heightNorm, float distance, float multiplier, float weight", str9, ") {\n      vec2 mergedResult = evaluateRefraction(\n        p, heightNorm, distance, multiplier, weight, materialSize, cornerRadii, refractionHeight, ");
        bjb.A(str10, "\n      );\n      ", str8, sbT, z2);
        sbT.append("\n    }\n  ");
        return sbT.toString();
    }

    public static boolean G(int i, hj2 hj2Var, Object obj) throws vok {
        gj2 gj2Var = (gj2) hj2Var.d;
        int i2 = hj2Var.a;
        int i3 = i2 >>> 3;
        int i4 = i2 & 7;
        if (i4 == 0) {
            hj2Var.Q(0);
            ((rpk) obj).d(i3 << 3, Long.valueOf(gj2Var.P()));
            return true;
        }
        if (i4 == 1) {
            hj2Var.Q(1);
            ((rpk) obj).d((i3 << 3) | 1, Long.valueOf(gj2Var.R()));
            return true;
        }
        if (i4 == 2) {
            ((rpk) obj).d((i3 << 3) | 2, hj2Var.Y());
            return true;
        }
        if (i4 != 3) {
            if (i4 == 4) {
                if (i != 0) {
                    return false;
                }
                vbd.v("Protocol message end-group tag did not match expected tag.");
                return false;
            }
            if (i4 != 5) {
                vbd.u();
                return false;
            }
            hj2Var.Q(5);
            ((rpk) obj).d((i3 << 3) | 5, Integer.valueOf(gj2Var.S()));
            return true;
        }
        rpk rpkVarA = rpk.a();
        int i5 = i3 << 3;
        int i6 = i + 1;
        if (i6 >= 100) {
            vbd.v("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
            return false;
        }
        while (hj2Var.X() != Integer.MAX_VALUE && G(i6, hj2Var, rpkVarA)) {
        }
        if ((i5 | 4) != hj2Var.a) {
            vbd.v("Protocol message end-group tag did not match expected tag.");
            return false;
        }
        if (rpkVarA.e) {
            rpkVarA.e = false;
        }
        ((rpk) obj).d(i5 | 3, rpkVarA);
        return true;
    }

    public static final rpk H(Object obj) {
        gok gokVar = (gok) obj;
        rpk rpkVar = gokVar.zzc;
        if (rpkVar != rpk.f) {
            return rpkVar;
        }
        rpk rpkVarA = rpk.a();
        gokVar.zzc = rpkVarA;
        return rpkVarA;
    }

    public static String c(boolean z2, boolean z3) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 20; i++) {
            if (z2) {
                str5 = "vec2(offset";
                str6 = " * blurScale, 0.0)";
            } else {
                str5 = "vec2(0.0, offset";
                str6 = " * blurScale)";
            }
            String strK = tb2.k(i, str5, str6);
            sb.append("if (weight" + i + " > 0.0) {");
            sb.append('\n');
            sb.append(tb2.l("  vec2 direction", i, " = ", strK, ";"));
            sb.append('\n');
            sb.append("  result += weight" + i + " * content.eval(clampSample(coord - direction" + i + "));");
            sb.append('\n');
            sb.append("  result += weight" + i + " * content.eval(clampSample(coord + direction" + i + "));");
            sb.append("\n}\n");
        }
        String string = sb.toString();
        StringBuilder sb2 = new StringBuilder();
        for (int i2 = 0; i2 < 20; i2++) {
            sb2.append("uniform float offset" + i2 + ";");
            sb2.append('\n');
            sb2.append("uniform float weight" + i2 + ";");
            sb2.append('\n');
        }
        String string2 = sb2.toString();
        if (z3) {
            str = "uniform shader mask;";
            str3 = "uniform float maskCoordinateScale;";
            str2 = "clamp(mask.eval(max(coord - materialOrigin, vec2(0.0)) * maskCoordinateScale).a, 0.0, 1.0)";
            str4 = "if (blurScale <= 0.0001) { return content.eval(clampSample(coord)); }";
        } else {
            str = "";
            str2 = "1.0";
            str3 = "";
            str4 = str3;
        }
        StringBuilder sbT = tb2.t("\n      uniform shader content;\n      ", str, "\n      uniform float2 sampleSize;\n      uniform float2 materialOrigin;\n      ", str3, "\n      uniform float centerWeight;\n      uniform float sourceIsOpaque;\n      ");
        tb2.A(sbT, string2, "\n\n      vec2 clampSample(vec2 coord) {\n        return clamp(coord, vec2(0.5), sampleSize - vec2(0.5));\n      }\n\n      vec4 main(vec2 coord) {\n        float blurScale = ", str2, ";\n        ");
        return cg5.r(sbT, str4, "\n        vec4 result = content.eval(clampSample(coord)) * centerWeight;\n        ", string, "\n        // Runtime image filters can crop the child to the requested output, even with padded\n        // captures. For an opaque source, lost alpha identifies unavailable taps. Normalize\n        // the surviving samples rather than introducing a dark band that refraction pulls inwards.\n        // This is a truncated-kernel boundary rule; it does not reconstruct missing colours.\n        if (sourceIsOpaque > 0.5 && result.a > 0.0001) {\n          return vec4(result.rgb / result.a, 1.0);\n        }\n        return result.a > 0.0 ? result : vec4(0.0);\n      }\n    ");
    }

    public static String m(int i) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        String str10;
        String str11;
        String str12;
        String str13;
        String strQ;
        boolean z2 = (i & 1) == 0;
        boolean z3 = (i & 2) != 0;
        boolean z4 = (i & 4) == 0;
        String str14 = z3 ? "\n    uniform float detailWidth;\n    uniform float detailIntensity;\n    uniform float detailVisibility;\n    " : "";
        String strConcat = z2 ? y(true, true, false).concat("uniform float interactionOpticalActive;") : "";
        if (z4) {
            str = "\n    layout(color) uniform vec4 memberTint0;\n    layout(color) uniform vec4 memberTint1;\n    layout(color) uniform vec4 memberTint2;\n    layout(color) uniform vec4 memberTint3;\n    \n    uniform float4 memberRects[4];\n    uniform float4 memberLayoutRects[4];\n    uniform float4 memberRadii[4];\n    uniform float memberSmoothing[4];\n    // Declared as float because AGSL does not support int uniforms.\n    uniform float memberCount;\n\n    float smoothMin(float a, float b, float k) {\n      if (k <= 0.0) return min(a, b);\n      float h = max(k - abs(a - b), 0.0) / k;\n      return min(a, b) - h * h * k * 0.25;\n    }\n\n    float memberSd(vec2 localCoord, float4 rect, float4 radii) {\n      return sdRoundedRect(localCoord - rect.xy, rect.zw, radii);\n    }\n\n    float shapeSd(vec2 localCoord) {\n      float d = memberSd(localCoord, memberRects[0], memberRadii[0]);\n      for (int i = 1; i < 4; i++) {\n        if (float(i) >= memberCount) break;\n        d = smoothMin(d, memberSd(localCoord, memberRects[i], memberRadii[i]), memberSmoothing[i]);\n      }\n      return d;\n    }\n\n    vec4 memberDistances(vec2 localCoord) {\n      vec4 d = vec4(0.0);\n      d[0] = memberSd(localCoord, memberRects[0], memberRadii[0]);\n      for (int i = 1; i < 4; i++) {\n        if (float(i) >= memberCount) break;\n        d[i] = memberSd(localCoord, memberRects[i], memberRadii[i]);\n      }\n      return d;\n    }\n\n    float shapeSdFromDistances(vec4 memberDistances) {\n      float d = memberDistances[0];\n      for (int i = 1; i < 4; i++) {\n        if (float(i) >= memberCount) break;\n        d = smoothMin(d, memberDistances[i], memberSmoothing[i]);\n      }\n      return d;\n    }\n\n    // Each member's share of the smooth minimum, independent of member order: members within the\n    // largest smoothing radius of the nearest one share it, and otherwise the nearest one wins.\n    vec4 memberWeightsFromDistances(vec4 d) {\n      float nearest = d[0];\n      float k = 0.001;\n      for (int i = 1; i < 4; i++) {\n        if (float(i) >= memberCount) break;\n        nearest = min(nearest, d[i]);\n        k = max(k, memberSmoothing[i]);\n      }\n      vec4 w = vec4(0.0);\n      float total = 0.0;\n      for (int i = 0; i < 4; i++) {\n        if (float(i) >= memberCount) break;\n        float share = max(k - (d[i] - nearest), 0.0);\n        w[i] = share * share;\n        total += w[i];\n      }\n      return w / max(total, 0.000001);\n    }\n\n    vec4 memberWeights(vec2 localCoord) {\n      return memberWeightsFromDistances(memberDistances(localCoord));\n    }\n\n    // Blends unpremultiplied colours in premultiplied space, so a transparent member fades out.\n    vec4 blendMemberColors(vec4 w, vec4 c0, vec4 c1, vec4 c2, vec4 c3) {\n      vec4 p = w.x * vec4(c0.rgb * c0.a, c0.a) + w.y * vec4(c1.rgb * c1.a, c1.a) +\n        w.z * vec4(c2.rgb * c2.a, c2.a) + w.w * vec4(c3.rgb * c3.a, c3.a);\n      return p.a > 0.0001 ? vec4(p.rgb / p.a, p.a) : vec4(0.0);\n    }\n\n    // The member with the largest share is the nearest one, as the shares fall with distance.\n    float4 nearestMemberRect(vec4 w) {\n      float4 rect = memberRects[0];\n      float largest = w[0];\n      for (int i = 1; i < 4; i++) {\n        if (float(i) >= memberCount) break;\n        if (w[i] > largest) {\n          largest = w[i];\n          rect = memberRects[i];\n        }\n      }\n      return rect;\n    }\n    \n    vec2 shapeGradientOver(vec2 localCoord, float step) {\n      float delta = max(step, 0.0001);\n      vec2 dx = vec2(delta, 0.0);\n      vec2 dy = vec2(0.0, delta);\n      return vec2(\n        shapeSd(localCoord + dx) - shapeSd(localCoord - dx),\n        shapeSd(localCoord + dy) - shapeSd(localCoord - dy)\n      ) * (0.5 / delta);\n    }\n\n    vec2 shapeGradient(vec2 localCoord) {\n      return shapeGradientOver(localCoord, sampleStep);\n    }\n\n    // Maps a field point back through each pressed member's press transform to its unpressed\n    // layout point, weighted by member ownership, so a pressed member samples the content it would\n    // sample drawn alone. An unpressed member maps every point to itself.\n    vec2 mergedSampleOffset(vec2 localCoord, vec4 w) {\n      vec2 offset = vec2(0.0);\n      for (int i = 0; i < 4; i++) {\n        if (float(i) >= memberCount) break;\n        vec4 rect = memberRects[i];\n        vec4 layoutRect = memberLayoutRects[i];\n        offset += w[i] * (layoutRect.xy + (localCoord - rect.xy) * (layoutRect.zw / rect.zw) - localCoord);\n      }\n      return offset;\n    }\n\n    // Normalized by the member's half size, so the press transform leaves it unchanged.\n    float memberCornerWeight(vec2 localCoord, vec4 w) {\n      float4 member = nearestMemberRect(w);\n      vec2 memberHalfSize = member.zw * 0.5;\n      vec2 memberCentered = localCoord - member.xy - memberHalfSize;\n      return abs(\n        (memberCentered.x * memberCentered.y) / max(memberHalfSize.x * memberHalfSize.y, 0.001)\n      );\n    }\n\n    // Each member caps displacement at half its own shortest side. Blending those caps by the\n    // members' field weights keeps a large member's cap away from a small one, and stays\n    // continuous across a bridge.\n    float mergeMaxDisplacement(vec4 w) {\n      float cap = 0.0;\n      for (int i = 0; i < 4; i++) {\n        if (float(i) >= memberCount) break;\n        cap += w[i] * min(memberRects[i].z, memberRects[i].w) * 0.5;\n      }\n      return cap;\n    }\n    ";
            str2 = "\n    uniform float2 memberOpticalPositions[4];\n    uniform float memberOpticalRadii[4];\n    uniform float memberRefractionMultipliers[4];\n    uniform float memberWhitePointDeltas[4];\n\n    uniform float4 memberStandaloneWeights;\n\n    vec2 mergedOpticalValues(vec2 localCoord, vec4 w) {\n      float multiplierDelta = 0.0;\n      float whitePointDelta = 0.0;\n      for (int i = 0; i < 4; i++) {\n        if (float(i) >= memberCount) break;\n        float normalized = distance(localCoord, memberOpticalPositions[i]) /\n          max(memberOpticalRadii[i], 0.0001);\n        float interactionWeight = 1.0 - smootherstep(clamp(normalized, 0.0, 1.0));\n        float weight = w[i] * interactionWeight;\n        multiplierDelta += weight * (memberRefractionMultipliers[i] - 1.0);\n        whitePointDelta += weight * memberWhitePointDeltas[i];\n      }\n      return vec2(clamp(1.0 + multiplierDelta, 0.0, 2.0), whitePointDelta);\n    }\n    ";
        } else {
            str = "";
            str2 = str;
        }
        String strD = D(z4);
        String str15 = z2 ? "\n    float interactionFalloff(vec2 coord) {\n      float normalized = distance(coord, interactionPosition) / max(interactionRadius, 0.0001);\n      return 1.0 - smootherstep(clamp(normalized, 0.0, 1.0));\n    }\n  " : "";
        String strA = A(z4);
        String strP = z4 ? "\n      vec4 memberDistancesAtCoord = memberDistances(localCoord);\n      float outputSd = shapeSdFromDistances(memberDistancesAtCoord);\n      " : lra.p("float outputSd = ", C("localCoord", z4), ";");
        if (z4) {
            str3 = "\n      vec4 w = memberWeightsFromDistances(memberDistancesAtCoord);\n      vec2 memberOptics = mergedOpticalValues(localCoord, w);\n      float localizedRefractionMultiplier = memberOptics.x;\n      float localizedWhitePoint = clamp(whitePoint + memberOptics.y, -1.0, 1.0);\n      ";
        } else {
            str3 = z2 ? "\n      float localizedRefractionMultiplier = 1.0;\n      float localizedWhitePoint = whitePoint;\n      if (interactionOpticalActive > 0.5) {\n        float interactionWeight = interactionFalloff(coord);\n        localizedRefractionMultiplier =\n          mix(1.0, interactionRefractionMultiplier, interactionWeight);\n        localizedWhitePoint = clamp(\n          whitePoint + interactionWhitePointDelta * interactionWeight,\n          -1.0,\n          1.0\n        );\n      }\n      " : "";
        }
        if (z4) {
            str4 = "0.0";
            str5 = "vec2 sampleOffset = mergedSampleOffset(localCoord, w);\n      vec2 sampleDisplacement;\n      ";
        } else {
            str4 = "opticalFieldWeight()";
            str5 = "";
        }
        String str16 = (z2 || z4) ? "localizedRefractionMultiplier" : "1.0";
        if (z4) {
            str6 = ", w, sampleDisplacement";
            str7 = "";
            str8 = "coord + sampleOffset + sampleDisplacement";
            str9 = "memberCornerWeight(localCoord, w)";
            str10 = "sampleDisplacement";
            str11 = ", w";
        } else {
            str7 = "";
            str11 = str7;
            str8 = "coord + displacement";
            str10 = "displacement";
            str6 = str11;
            str9 = "abs(\n        (centeredCoord.x * centeredCoord.y) / max(halfSize.x * halfSize.y, 0.001)\n      )";
        }
        String str17 = (z2 != 0 || z4) ? "localizedWhitePoint" : "whitePoint";
        if (z4) {
            str12 = "vec4 mergedTint = blendMemberColors(w, memberTint0, memberTint1, memberTint2, memberTint3);\n      vec3 tintedColor = mix(gradedColor, mergedTint.rgb, mergedTint.a);";
            str13 = "coord + sampleOffset";
        } else {
            str12 = "vec3 tintedColor = mix(gradedColor, tintColor.rgb, tintColor.a);";
            str13 = "coord";
        }
        String str18 = str12;
        String str19 = str13;
        if (z3) {
            strQ = bjb.q("\n      float detailAlpha = 0.0;\n      float maxPossibleDisplacement = min(\n        ", (z2 || z4) ? "abs(refractionScale * refractionStrength) * max(1.0, localizedRefractionMultiplier)" : "abs(refractionScale * refractionStrength)", ",\n        length(sampleSize)\n      );\n      if (outputDistToEdge <= detailWidth + maxPossibleDisplacement) {\n        vec2 refractedLocalCoord = localCoord + displacement;\n        float refractedSd = ", C("refractedLocalCoord", z4), ";\n        float sourceDistToEdge = max(-refractedSd, 0.0);\n        float sourceShapeMask = edgeSoftness <= 0.0\n          ? 1.0\n          : smootherstep(clamp(sourceDistToEdge / max(edgeSoftness, 0.0001), 0.0, 1.0));\n        float detailRamp = max(detailWidth * 0.25, 0.0001);\n        float innerEnvelope = smootherstep(\n          clamp((sourceDistToEdge - detailWidth * 0.5) / detailRamp, 0.0, 1.0)\n        );\n        float outerEnvelope = 1.0 - smootherstep(\n          clamp(sourceDistToEdge / max(detailWidth, 0.0001), 0.0, 1.0)\n        );\n        detailAlpha =\n          sourceShapeMask * innerEnvelope * outerEnvelope * detailIntensity * detailVisibility;\n      }\n      opticalColor *= 1.0 - detailAlpha;\n      ");
        } else {
            strQ = str7;
        }
        StringBuilder sbT = tb2.t("\n    uniform shader content;\n    uniform float2 sampleSize;\n    uniform float2 materialOrigin;\n    uniform float2 materialSize;\n    uniform float sampleStep;\n    uniform float refractionStrength;\n    uniform float refractionFoldStrength;\n    uniform float ambientResponse;\n    uniform float edgeSoftness;\n    uniform float refractionHeight;\n    uniform float edgeRefractionWidth;\n    uniform float chromaticAberrationStrength;\n    uniform vec4 cornerRadii;\n    layout(color) uniform vec4 tintColor;\n    // Declared as float because AGSL does not support int uniforms.\n    uniform float surfaceProfile;\n    // Declared as float because AGSL does not support int uniforms.\n    uniform float chromaticAberrationMode;\n    uniform float contrast;\n    uniform float whitePoint;\n    uniform float chromaMultiplier;\n    uniform float refractionScale;\n    uniform float contentNormalBlend;\n    uniform float fresnelExponent;\n    ", str14, "\n    ", strConcat, "\n\n    vec2 materialCoord(vec2 coord) { return coord - materialOrigin; }\n\n    vec2 clampSample(vec2 coord) {\n      return clamp(coord, vec2(0.5), sampleSize - vec2(0.5));\n    }\n\n    vec2 clampMaterial(vec2 coord) {\n      return clamp(coord, vec2(0.0), materialSize);\n    }\n\n    \n    \n    float shapeCoverage(float sd, float pixelWidth) {\n      // Pixel coverage is independent of the authored optical edge softness and density.\n      // sampleStep is two physical pixels expressed in the current working coordinates.\n      // Keep the transition inside the existing silhouette, including caller-applied clips.\n      return clamp(-sd / max(pixelWidth, 0.0001), 0.0, 1.0);\n    }\n\n    float smootherstep(float x) {\n      float t = clamp(x, 0.0, 1.0);\n      return t * t * t * (t * (t * 6.0 - 15.0) + 10.0);\n    }\n\n    float sdRectangle(vec2 localCoord, vec2 size) {\n      vec2 halfSize = size * 0.5;\n      vec2 edgeDistance = abs(localCoord - halfSize) - halfSize;\n      float outside = length(max(edgeDistance, 0.0));\n      float inside = min(max(edgeDistance.x, edgeDistance.y), 0.0);\n      return outside + inside;\n    }\n\n    float sdRoundedRect(vec2 localCoord, vec2 size, vec4 radii) {\n      float sd = sdRectangle(localCoord, size);\n      if (localCoord.x < radii.x && localCoord.y < radii.x) {\n        sd = max(sd, length(localCoord - vec2(radii.x)) - radii.x);\n      }\n      if (localCoord.x > size.x - radii.y && localCoord.y < radii.y) {\n        sd = max(sd, length(localCoord - vec2(size.x - radii.y, radii.y)) - radii.y);\n      }\n      if (localCoord.x > size.x - radii.z && localCoord.y > size.y - radii.z) {\n        sd = max(\n          sd,\n          length(localCoord - vec2(size.x - radii.z, size.y - radii.z)) - radii.z\n        );\n      }\n      if (localCoord.x < radii.w && localCoord.y > size.y - radii.w) {\n        sd = max(sd, length(localCoord - vec2(radii.w, size.y - radii.w)) - radii.w);\n      }\n      return sd;\n    }\n\n    vec2 safeNormalize(vec2 value, vec2 fallback) {\n      float len = length(value);\n      return len > 0.0001 ? value / len : fallback;\n    }\n  \n\n    \n    vec4 reversedSmootherstep(vec4 t) {\n      t = clamp(t, 0.0, 1.0);\n      return vec4(1.0) - t * t * t * (t * (t * 6.0 - 15.0) + 10.0);\n    }\n\n    vec2 gradSdRectangle(vec2 localCoord, vec2 size, float blendWidth) {\n      vec4 edgeDistance = vec4(\n        -localCoord.x,\n        localCoord.x - size.x,\n        -localCoord.y,\n        localCoord.y - size.y\n      );\n      float maxDistance = max(\n        max(edgeDistance.x, edgeDistance.y),\n        max(edgeDistance.z, edgeDistance.w)\n      );\n      vec4 weights = reversedSmootherstep(\n        (vec4(maxDistance) - edgeDistance) / blendWidth\n      );\n      float totalWeight = dot(weights, vec4(1.0));\n      return vec2(weights.y - weights.x, weights.w - weights.z) /\n        max(totalWeight, 0.0001);\n    }\n\n    vec2 gradSdRoundedRect(vec2 localCoord, vec2 size, vec4 radii, float blendWidth) {\n      vec2 rectangleGradient = gradSdRectangle(localCoord, size, blendWidth);\n      vec2 topLeftDelta = min(localCoord - vec2(radii.x), vec2(0.0));\n      vec2 topRightDelta = vec2(\n        max(localCoord.x - (size.x - radii.y), 0.0),\n        min(localCoord.y - radii.y, 0.0)\n      );\n      vec2 bottomRightDelta = max(\n        localCoord - vec2(size.x - radii.z, size.y - radii.z),\n        vec2(0.0)\n      );\n      vec2 bottomLeftDelta = vec2(\n        min(localCoord.x - radii.w, 0.0),\n        max(localCoord.y - (size.y - radii.w), 0.0)\n      );\n      vec4 cornerWeights = vec4(\n        smootherstep(clamp(length(topLeftDelta) / max(radii.x, 0.0001), 0.0, 1.0)),\n        smootherstep(clamp(length(topRightDelta) / max(radii.y, 0.0001), 0.0, 1.0)),\n        smootherstep(clamp(length(bottomRightDelta) / max(radii.z, 0.0001), 0.0, 1.0)),\n        smootherstep(clamp(length(bottomLeftDelta) / max(radii.w, 0.0001), 0.0, 1.0))\n      );\n      vec2 cornerGradient = safeNormalize(\n        safeNormalize(topLeftDelta, rectangleGradient) * cornerWeights.x +\n          safeNormalize(topRightDelta, rectangleGradient) * cornerWeights.y +\n          safeNormalize(bottomRightDelta, rectangleGradient) * cornerWeights.z +\n          safeNormalize(bottomLeftDelta, rectangleGradient) * cornerWeights.w,\n        rectangleGradient\n      );\n      float cornerWeight = max(\n        max(cornerWeights.x, cornerWeights.y),\n        max(cornerWeights.z, cornerWeights.w)\n      );\n      return mix(rectangleGradient, cornerGradient, cornerWeight);\n    }\n\n  \n  ");
        tb2.A(sbT, str, str2, "\n\n    ", strD);
        tb2.A(sbT, "\n\n    ", str15, "\n\n    vec4 sampleDepth(vec2 coord) {\n      return content.eval(clampSample(coord));\n    }\n\n    ", strA);
        tb2.A(sbT, "\n\n    vec4 main(vec2 coord) {\n      vec2 localCoord = materialCoord(coord);\n      vec2 halfSize = materialSize * 0.5;\n      vec2 centeredCoord = localCoord - halfSize;\n      ", strP, "\n      float coverage = shapeCoverage(outputSd, sampleStep * 0.5);\n      if (coverage <= 0.0) return vec4(0.0);\n\n      float outputDistToEdge = max(-outputSd, 0.0);\n      float shapeMask = edgeSoftness <= 0.0\n        ? 1.0\n        : smootherstep(clamp(outputDistToEdge / max(edgeSoftness, 0.0001), 0.0, 1.0));\n      ", str3);
        tb2.A(sbT, "\n      float fieldWeight = ", str4, ";\n      float opticalDistance =\n        opticalDistanceFromSignedDistance(localCoord, outputSd, fieldWeight);\n      float heightNorm = surfaceHeightNormFromOpticalDistance(opticalDistance);\n      ", str5);
        tb2.A(sbT, "vec2 displacement = refractionDisplacement(\n        localCoord,\n        heightNorm,\n        edgeRefractionWidth >= 0.0 ? outputDistToEdge : opticalDistance,\n        ", str16, ",\n        fieldWeight", str6);
        tb2.A(sbT, "\n      );\n      vec2 refractCoord = clampSample(", str8, ");\n\n      float cornerWeight = ", str9);
        tb2.A(sbT, ";\n      vec2 chromaOffset =\n        ", str10, " * chromaticAberrationStrength * 0.5 * cornerWeight;\n      vec4 refractedCenter = sampleDepth(refractCoord);\n      vec3 refractedStraightColor =\n        sampleChroma(refractCoord, chromaOffset, refractedCenter);\n\n      float ambient = 1.0;\n      if (ambientResponse > 0.0) {\n        float clampedAmbientResponse = clamp(ambientResponse, 0.0, 1.0);\n        if (fresnelExponent == 0.0) {\n          ambient = 1.0 + clampedAmbientResponse;\n        } else {\n          vec2 gradient = surfaceLightingGradient(localCoord, outputSd, fieldWeight", str11);
        tb2.A(sbT, ");\n          vec3 shapeNormal = normalize(vec3(-gradient.x, -gradient.y, 1.0));\n          vec3 normal = shapeNormal;\n          if (contentNormalBlend > 0.0) {\n            vec3 contentNormal = computeContentNormal(refractCoord, refractedCenter);\n            normal = normalize(mix(shapeNormal, contentNormal, contentNormalBlend));\n          }\n          float fresnelBase =\n            1.0 - max(dot(normal, vec3(0.0, 0.0, 1.0)), 0.0);\n          float fresnel = fresnelExponent == 3.0\n            ? fresnelBase * fresnelBase * fresnelBase\n            : pow(fresnelBase, fresnelExponent);\n          ambient = mix(1.0, 1.0 + fresnel, clampedAmbientResponse);\n        }\n      }\n      vec3 gradedColor = applyColorGrading(\n        refractedStraightColor,\n        ", str17, "\n      );\n      gradedColor = clamp(gradedColor, 0.0, 1.0);\n      ", str18);
        tb2.A(sbT, "\n      vec4 opticalColor = premultiply(applyAmbient(tintedColor, ambient), refractedCenter.a);\n      if (shapeMask < 1.0) {\n        opticalColor = mix(sampleDepth(", str19, "), opticalColor, shapeMask);\n      }\n\n      ", strQ);
        sbT.append("\n      return opticalColor.a > 0.0 ? opticalColor * coverage : vec4(0.0);\n    }\n  ");
        return sbT.toString();
    }

    public static String o(boolean z2) {
        String str;
        String strY;
        String str2 = "";
        if (z2) {
            str = "\n    uniform float4 memberRects[4];\n    uniform float4 memberLayoutRects[4];\n    uniform float4 memberRadii[4];\n    uniform float memberSmoothing[4];\n    // Declared as float because AGSL does not support int uniforms.\n    uniform float memberCount;\n\n    float smoothMin(float a, float b, float k) {\n      if (k <= 0.0) return min(a, b);\n      float h = max(k - abs(a - b), 0.0) / k;\n      return min(a, b) - h * h * k * 0.25;\n    }\n\n    float memberSd(vec2 localCoord, float4 rect, float4 radii) {\n      return sdRoundedRect(localCoord - rect.xy, rect.zw, radii);\n    }\n\n    float shapeSd(vec2 localCoord) {\n      float d = memberSd(localCoord, memberRects[0], memberRadii[0]);\n      for (int i = 1; i < 4; i++) {\n        if (float(i) >= memberCount) break;\n        d = smoothMin(d, memberSd(localCoord, memberRects[i], memberRadii[i]), memberSmoothing[i]);\n      }\n      return d;\n    }\n\n    vec4 memberDistances(vec2 localCoord) {\n      vec4 d = vec4(0.0);\n      d[0] = memberSd(localCoord, memberRects[0], memberRadii[0]);\n      for (int i = 1; i < 4; i++) {\n        if (float(i) >= memberCount) break;\n        d[i] = memberSd(localCoord, memberRects[i], memberRadii[i]);\n      }\n      return d;\n    }\n\n    float shapeSdFromDistances(vec4 memberDistances) {\n      float d = memberDistances[0];\n      for (int i = 1; i < 4; i++) {\n        if (float(i) >= memberCount) break;\n        d = smoothMin(d, memberDistances[i], memberSmoothing[i]);\n      }\n      return d;\n    }\n\n    // Each member's share of the smooth minimum, independent of member order: members within the\n    // largest smoothing radius of the nearest one share it, and otherwise the nearest one wins.\n    vec4 memberWeightsFromDistances(vec4 d) {\n      float nearest = d[0];\n      float k = 0.001;\n      for (int i = 1; i < 4; i++) {\n        if (float(i) >= memberCount) break;\n        nearest = min(nearest, d[i]);\n        k = max(k, memberSmoothing[i]);\n      }\n      vec4 w = vec4(0.0);\n      float total = 0.0;\n      for (int i = 0; i < 4; i++) {\n        if (float(i) >= memberCount) break;\n        float share = max(k - (d[i] - nearest), 0.0);\n        w[i] = share * share;\n        total += w[i];\n      }\n      return w / max(total, 0.000001);\n    }\n\n    vec4 memberWeights(vec2 localCoord) {\n      return memberWeightsFromDistances(memberDistances(localCoord));\n    }\n\n    // Blends unpremultiplied colours in premultiplied space, so a transparent member fades out.\n    vec4 blendMemberColors(vec4 w, vec4 c0, vec4 c1, vec4 c2, vec4 c3) {\n      vec4 p = w.x * vec4(c0.rgb * c0.a, c0.a) + w.y * vec4(c1.rgb * c1.a, c1.a) +\n        w.z * vec4(c2.rgb * c2.a, c2.a) + w.w * vec4(c3.rgb * c3.a, c3.a);\n      return p.a > 0.0001 ? vec4(p.rgb / p.a, p.a) : vec4(0.0);\n    }\n\n    // The member with the largest share is the nearest one, as the shares fall with distance.\n    float4 nearestMemberRect(vec4 w) {\n      float4 rect = memberRects[0];\n      float largest = w[0];\n      for (int i = 1; i < 4; i++) {\n        if (float(i) >= memberCount) break;\n        if (w[i] > largest) {\n          largest = w[i];\n          rect = memberRects[i];\n        }\n      }\n      return rect;\n    }\n    \n    uniform float2 memberLightPositions[4];\n    uniform float memberLightRadii[4];\n    uniform float memberLightIntensities[4];\n\n    float memberLight(vec2 localCoord) {\n      vec4 w = memberWeights(localCoord);\n      float light = 0.0;\n      for (int i = 0; i < 4; i++) {\n        if (float(i) >= memberCount) break;\n        float normalized = distance(localCoord, memberLightPositions[i]) / max(memberLightRadii[i], 0.0001);\n        light += w[i] * memberLightIntensities[i] * (1.0 - smootherstep(clamp(normalized, 0.0, 1.0)));\n      }\n      return light;\n    }\n    ";
            strY = "";
        } else {
            str = "";
            str2 = "\n    float interactionFalloff(vec2 coord) {\n      float normalized = distance(coord, interactionPosition) / max(interactionRadius, 0.0001);\n      return 1.0 - smootherstep(clamp(normalized, 0.0, 1.0));\n    }\n  ";
            strY = y(false, false, true);
        }
        String strC = C("localCoord", z2);
        String str3 = z2 ? "memberLight(localCoord)" : "interactionFalloff(coord) * interactionLightingIntensity";
        StringBuilder sbT = tb2.t("\n    uniform shader content;\n    uniform float2 materialOrigin;\n    uniform float2 materialSize;\n    uniform vec4 cornerRadii;\n    uniform float edgeSoftness;\n    ", strY, "\n\n    \n    \n    float shapeCoverage(float sd, float pixelWidth) {\n      // Pixel coverage is independent of the authored optical edge softness and density.\n      // sampleStep is two physical pixels expressed in the current working coordinates.\n      // Keep the transition inside the existing silhouette, including caller-applied clips.\n      return clamp(-sd / max(pixelWidth, 0.0001), 0.0, 1.0);\n    }\n\n    float smootherstep(float x) {\n      float t = clamp(x, 0.0, 1.0);\n      return t * t * t * (t * (t * 6.0 - 15.0) + 10.0);\n    }\n\n    float sdRectangle(vec2 localCoord, vec2 size) {\n      vec2 halfSize = size * 0.5;\n      vec2 edgeDistance = abs(localCoord - halfSize) - halfSize;\n      float outside = length(max(edgeDistance, 0.0));\n      float inside = min(max(edgeDistance.x, edgeDistance.y), 0.0);\n      return outside + inside;\n    }\n\n    float sdRoundedRect(vec2 localCoord, vec2 size, vec4 radii) {\n      float sd = sdRectangle(localCoord, size);\n      if (localCoord.x < radii.x && localCoord.y < radii.x) {\n        sd = max(sd, length(localCoord - vec2(radii.x)) - radii.x);\n      }\n      if (localCoord.x > size.x - radii.y && localCoord.y < radii.y) {\n        sd = max(sd, length(localCoord - vec2(size.x - radii.y, radii.y)) - radii.y);\n      }\n      if (localCoord.x > size.x - radii.z && localCoord.y > size.y - radii.z) {\n        sd = max(\n          sd,\n          length(localCoord - vec2(size.x - radii.z, size.y - radii.z)) - radii.z\n        );\n      }\n      if (localCoord.x < radii.w && localCoord.y > size.y - radii.w) {\n        sd = max(sd, length(localCoord - vec2(radii.w, size.y - radii.w)) - radii.w);\n      }\n      return sd;\n    }\n\n    vec2 safeNormalize(vec2 value, vec2 fallback) {\n      float len = length(value);\n      return len > 0.0001 ? value / len : fallback;\n    }\n  \n\n    \n    vec4 reversedSmootherstep(vec4 t) {\n      t = clamp(t, 0.0, 1.0);\n      return vec4(1.0) - t * t * t * (t * (t * 6.0 - 15.0) + 10.0);\n    }\n\n    vec2 gradSdRectangle(vec2 localCoord, vec2 size, float blendWidth) {\n      vec4 edgeDistance = vec4(\n        -localCoord.x,\n        localCoord.x - size.x,\n        -localCoord.y,\n        localCoord.y - size.y\n      );\n      float maxDistance = max(\n        max(edgeDistance.x, edgeDistance.y),\n        max(edgeDistance.z, edgeDistance.w)\n      );\n      vec4 weights = reversedSmootherstep(\n        (vec4(maxDistance) - edgeDistance) / blendWidth\n      );\n      float totalWeight = dot(weights, vec4(1.0));\n      return vec2(weights.y - weights.x, weights.w - weights.z) /\n        max(totalWeight, 0.0001);\n    }\n\n    vec2 gradSdRoundedRect(vec2 localCoord, vec2 size, vec4 radii, float blendWidth) {\n      vec2 rectangleGradient = gradSdRectangle(localCoord, size, blendWidth);\n      vec2 topLeftDelta = min(localCoord - vec2(radii.x), vec2(0.0));\n      vec2 topRightDelta = vec2(\n        max(localCoord.x - (size.x - radii.y), 0.0),\n        min(localCoord.y - radii.y, 0.0)\n      );\n      vec2 bottomRightDelta = max(\n        localCoord - vec2(size.x - radii.z, size.y - radii.z),\n        vec2(0.0)\n      );\n      vec2 bottomLeftDelta = vec2(\n        min(localCoord.x - radii.w, 0.0),\n        max(localCoord.y - (size.y - radii.w), 0.0)\n      );\n      vec4 cornerWeights = vec4(\n        smootherstep(clamp(length(topLeftDelta) / max(radii.x, 0.0001), 0.0, 1.0)),\n        smootherstep(clamp(length(topRightDelta) / max(radii.y, 0.0001), 0.0, 1.0)),\n        smootherstep(clamp(length(bottomRightDelta) / max(radii.z, 0.0001), 0.0, 1.0)),\n        smootherstep(clamp(length(bottomLeftDelta) / max(radii.w, 0.0001), 0.0, 1.0))\n      );\n      vec2 cornerGradient = safeNormalize(\n        safeNormalize(topLeftDelta, rectangleGradient) * cornerWeights.x +\n          safeNormalize(topRightDelta, rectangleGradient) * cornerWeights.y +\n          safeNormalize(bottomRightDelta, rectangleGradient) * cornerWeights.z +\n          safeNormalize(bottomLeftDelta, rectangleGradient) * cornerWeights.w,\n        rectangleGradient\n      );\n      float cornerWeight = max(\n        max(cornerWeights.x, cornerWeights.y),\n        max(cornerWeights.z, cornerWeights.w)\n      );\n      return mix(rectangleGradient, cornerGradient, cornerWeight);\n    }\n\n  \n  ", str, "\n\n    ");
        tb2.A(sbT, str2, "\n\n    vec4 main(vec2 coord) {\n      vec2 localCoord = coord - materialOrigin;\n      float sd = ", strC, ";\n      if (sd > 0.0) return vec4(0.0);\n      float shapeMask = edgeSoftness <= 0.0\n        ? 1.0\n        : smootherstep(clamp(max(-sd, 0.0) / max(edgeSoftness, 0.0001), 0.0, 1.0));\n      float light = ");
        return tb2.q(sbT, str3, " * shapeMask;\n      float contentAlpha = content.eval(coord).a;\n      float alpha = light * 0.32 * contentAlpha;\n      return vec4(vec3(alpha), alpha);\n    }\n  ");
    }

    public static String q(int i) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        String str10;
        String str11;
        boolean z2 = (i & 1) == 0;
        boolean z3 = (i & 2) == 0;
        String str12 = "";
        String strY = z2 ? y(true, true, false) : "";
        if (z3) {
            str = "\n    layout(color) uniform vec4 memberTint0;\n    layout(color) uniform vec4 memberTint1;\n    layout(color) uniform vec4 memberTint2;\n    layout(color) uniform vec4 memberTint3;\n    \n    uniform float4 memberRects[4];\n    uniform float4 memberLayoutRects[4];\n    uniform float4 memberRadii[4];\n    uniform float memberSmoothing[4];\n    // Declared as float because AGSL does not support int uniforms.\n    uniform float memberCount;\n\n    float smoothMin(float a, float b, float k) {\n      if (k <= 0.0) return min(a, b);\n      float h = max(k - abs(a - b), 0.0) / k;\n      return min(a, b) - h * h * k * 0.25;\n    }\n\n    float memberSd(vec2 localCoord, float4 rect, float4 radii) {\n      return sdRoundedRect(localCoord - rect.xy, rect.zw, radii);\n    }\n\n    float shapeSd(vec2 localCoord) {\n      float d = memberSd(localCoord, memberRects[0], memberRadii[0]);\n      for (int i = 1; i < 4; i++) {\n        if (float(i) >= memberCount) break;\n        d = smoothMin(d, memberSd(localCoord, memberRects[i], memberRadii[i]), memberSmoothing[i]);\n      }\n      return d;\n    }\n\n    vec4 memberDistances(vec2 localCoord) {\n      vec4 d = vec4(0.0);\n      d[0] = memberSd(localCoord, memberRects[0], memberRadii[0]);\n      for (int i = 1; i < 4; i++) {\n        if (float(i) >= memberCount) break;\n        d[i] = memberSd(localCoord, memberRects[i], memberRadii[i]);\n      }\n      return d;\n    }\n\n    float shapeSdFromDistances(vec4 memberDistances) {\n      float d = memberDistances[0];\n      for (int i = 1; i < 4; i++) {\n        if (float(i) >= memberCount) break;\n        d = smoothMin(d, memberDistances[i], memberSmoothing[i]);\n      }\n      return d;\n    }\n\n    // Each member's share of the smooth minimum, independent of member order: members within the\n    // largest smoothing radius of the nearest one share it, and otherwise the nearest one wins.\n    vec4 memberWeightsFromDistances(vec4 d) {\n      float nearest = d[0];\n      float k = 0.001;\n      for (int i = 1; i < 4; i++) {\n        if (float(i) >= memberCount) break;\n        nearest = min(nearest, d[i]);\n        k = max(k, memberSmoothing[i]);\n      }\n      vec4 w = vec4(0.0);\n      float total = 0.0;\n      for (int i = 0; i < 4; i++) {\n        if (float(i) >= memberCount) break;\n        float share = max(k - (d[i] - nearest), 0.0);\n        w[i] = share * share;\n        total += w[i];\n      }\n      return w / max(total, 0.000001);\n    }\n\n    vec4 memberWeights(vec2 localCoord) {\n      return memberWeightsFromDistances(memberDistances(localCoord));\n    }\n\n    // Blends unpremultiplied colours in premultiplied space, so a transparent member fades out.\n    vec4 blendMemberColors(vec4 w, vec4 c0, vec4 c1, vec4 c2, vec4 c3) {\n      vec4 p = w.x * vec4(c0.rgb * c0.a, c0.a) + w.y * vec4(c1.rgb * c1.a, c1.a) +\n        w.z * vec4(c2.rgb * c2.a, c2.a) + w.w * vec4(c3.rgb * c3.a, c3.a);\n      return p.a > 0.0001 ? vec4(p.rgb / p.a, p.a) : vec4(0.0);\n    }\n\n    // The member with the largest share is the nearest one, as the shares fall with distance.\n    float4 nearestMemberRect(vec4 w) {\n      float4 rect = memberRects[0];\n      float largest = w[0];\n      for (int i = 1; i < 4; i++) {\n        if (float(i) >= memberCount) break;\n        if (w[i] > largest) {\n          largest = w[i];\n          rect = memberRects[i];\n        }\n      }\n      return rect;\n    }\n    \n    vec2 shapeGradientOver(vec2 localCoord, float step) {\n      float delta = max(step, 0.0001);\n      vec2 dx = vec2(delta, 0.0);\n      vec2 dy = vec2(0.0, delta);\n      return vec2(\n        shapeSd(localCoord + dx) - shapeSd(localCoord - dx),\n        shapeSd(localCoord + dy) - shapeSd(localCoord - dy)\n      ) * (0.5 / delta);\n    }\n\n    vec2 shapeGradient(vec2 localCoord) {\n      return shapeGradientOver(localCoord, sampleStep);\n    }\n\n    // Maps a field point back through each pressed member's press transform to its unpressed\n    // layout point, weighted by member ownership, so a pressed member samples the content it would\n    // sample drawn alone. An unpressed member maps every point to itself.\n    vec2 mergedSampleOffset(vec2 localCoord, vec4 w) {\n      vec2 offset = vec2(0.0);\n      for (int i = 0; i < 4; i++) {\n        if (float(i) >= memberCount) break;\n        vec4 rect = memberRects[i];\n        vec4 layoutRect = memberLayoutRects[i];\n        offset += w[i] * (layoutRect.xy + (localCoord - rect.xy) * (layoutRect.zw / rect.zw) - localCoord);\n      }\n      return offset;\n    }\n\n    // Normalized by the member's half size, so the press transform leaves it unchanged.\n    float memberCornerWeight(vec2 localCoord, vec4 w) {\n      float4 member = nearestMemberRect(w);\n      vec2 memberHalfSize = member.zw * 0.5;\n      vec2 memberCentered = localCoord - member.xy - memberHalfSize;\n      return abs(\n        (memberCentered.x * memberCentered.y) / max(memberHalfSize.x * memberHalfSize.y, 0.001)\n      );\n    }\n\n    // Each member caps displacement at half its own shortest side. Blending those caps by the\n    // members' field weights keeps a large member's cap away from a small one, and stays\n    // continuous across a bridge.\n    float mergeMaxDisplacement(vec4 w) {\n      float cap = 0.0;\n      for (int i = 0; i < 4; i++) {\n        if (float(i) >= memberCount) break;\n        cap += w[i] * min(memberRects[i].z, memberRects[i].w) * 0.5;\n      }\n      return cap;\n    }\n    ";
            str2 = "\n    uniform float2 memberOpticalPositions[4];\n    uniform float memberOpticalRadii[4];\n    uniform float memberRefractionMultipliers[4];\n    uniform float memberWhitePointDeltas[4];\n\n    uniform float4 memberStandaloneWeights;\n\n    vec2 mergedOpticalValues(vec2 localCoord, vec4 w) {\n      float multiplierDelta = 0.0;\n      float whitePointDelta = 0.0;\n      for (int i = 0; i < 4; i++) {\n        if (float(i) >= memberCount) break;\n        float normalized = distance(localCoord, memberOpticalPositions[i]) /\n          max(memberOpticalRadii[i], 0.0001);\n        float interactionWeight = 1.0 - smootherstep(clamp(normalized, 0.0, 1.0));\n        float weight = w[i] * interactionWeight;\n        multiplierDelta += weight * (memberRefractionMultipliers[i] - 1.0);\n        whitePointDelta += weight * memberWhitePointDeltas[i];\n      }\n      return vec2(clamp(1.0 + multiplierDelta, 0.0, 2.0), whitePointDelta);\n    }\n    ";
        } else {
            str = "";
            str2 = str;
        }
        String strD = D(z3);
        String str13 = z2 ? "\n    float interactionFalloff(vec2 coord) {\n      float normalized = distance(coord, interactionPosition) / max(interactionRadius, 0.0001);\n      return 1.0 - smootherstep(clamp(normalized, 0.0, 1.0));\n    }\n  " : "";
        String strA = A(z3);
        String strP = z3 ? "\n      vec4 memberDistancesAtCoord = memberDistances(localCoord);\n      float sd = shapeSdFromDistances(memberDistancesAtCoord);\n      " : lra.p("float sd = ", C("localCoord", z3), ";");
        if (z3) {
            str3 = "\n      vec4 w = memberWeightsFromDistances(memberDistancesAtCoord);\n      vec2 memberOptics = mergedOpticalValues(localCoord, w);\n      float localizedRefractionMultiplier = memberOptics.x;\n      float localizedWhitePoint = clamp(whitePoint + memberOptics.y, -1.0, 1.0);\n      ";
        } else {
            str3 = z2 ? "\n      float interactionWeight = interactionFalloff(coord);\n      float localizedRefractionMultiplier =\n        mix(1.0, interactionRefractionMultiplier, interactionWeight);\n      float localizedWhitePoint = clamp(\n        whitePoint + interactionWhitePointDelta * interactionWeight,\n        -1.0,\n        1.0\n      );\n      " : "";
        }
        if (z3) {
            str4 = "0.0";
            str5 = "vec2 sampleOffset = mergedSampleOffset(localCoord, w);\n      vec2 sampleDisplacement;\n      ";
        } else {
            str4 = "opticalFieldWeight()";
            str5 = "";
        }
        String str14 = (z2 || z3) ? "localizedRefractionMultiplier" : "1.0";
        if (z3) {
            str6 = "sampleDisplacement";
            str7 = "memberCornerWeight(localCoord, w)";
            str8 = "coord + sampleOffset + sampleDisplacement";
            str9 = ", w, sampleDisplacement";
            str12 = ", w";
        } else {
            str6 = "displacement";
            str7 = "abs(\n        (centeredCoord.x * centeredCoord.y) / max(halfSize.x * halfSize.y, 0.001)\n      )";
            str8 = "coord + displacement";
            str9 = "";
        }
        String str15 = (z2 || z3) ? "localizedWhitePoint" : "whitePoint";
        if (z3 != 0) {
            str10 = "vec4 mergedTint = blendMemberColors(w, memberTint0, memberTint1, memberTint2, memberTint3);\n      vec3 tintedColor = mix(gradedColor, mergedTint.rgb, mergedTint.a);";
            str11 = "coord + sampleOffset";
        } else {
            str10 = "vec3 tintedColor = mix(gradedColor, tintColor.rgb, tintColor.a);";
            str11 = "coord";
        }
        String str16 = str10;
        String str17 = str11;
        String str18 = str12;
        String str19 = str7;
        StringBuilder sbT = tb2.t("\n    uniform shader content;\n    uniform float2 sampleSize;\n    uniform float2 materialOrigin;\n    uniform float2 materialSize;\n    uniform float sampleStep;\n    uniform float refractionStrength;\n    uniform float refractionFoldStrength;\n    uniform float ambientResponse;\n    uniform float edgeSoftness;\n    uniform float refractionHeight;\n    uniform float edgeRefractionWidth;\n    uniform float chromaticAberrationStrength;\n    uniform vec4 cornerRadii;\n    layout(color) uniform vec4 tintColor;\n    // Declared as float because AGSL does not support int uniforms.\n    uniform float surfaceProfile;\n    // Declared as float because AGSL does not support int uniforms.\n    uniform float chromaticAberrationMode;\n    uniform float contrast;\n    uniform float whitePoint;\n    uniform float chromaMultiplier;\n    uniform float refractionScale;\n    uniform float contentNormalBlend;\n    uniform float fresnelExponent;\n    ", strY, "\n\n    vec2 materialCoord(vec2 coord) { return coord - materialOrigin; }\n\n    vec2 clampSample(vec2 coord) {\n      return clamp(coord, vec2(0.5), sampleSize - vec2(0.5));\n    }\n\n    vec2 clampMaterial(vec2 coord) {\n      return clamp(coord, vec2(0.0), materialSize);\n    }\n\n    \n    \n    float shapeCoverage(float sd, float pixelWidth) {\n      // Pixel coverage is independent of the authored optical edge softness and density.\n      // sampleStep is two physical pixels expressed in the current working coordinates.\n      // Keep the transition inside the existing silhouette, including caller-applied clips.\n      return clamp(-sd / max(pixelWidth, 0.0001), 0.0, 1.0);\n    }\n\n    float smootherstep(float x) {\n      float t = clamp(x, 0.0, 1.0);\n      return t * t * t * (t * (t * 6.0 - 15.0) + 10.0);\n    }\n\n    float sdRectangle(vec2 localCoord, vec2 size) {\n      vec2 halfSize = size * 0.5;\n      vec2 edgeDistance = abs(localCoord - halfSize) - halfSize;\n      float outside = length(max(edgeDistance, 0.0));\n      float inside = min(max(edgeDistance.x, edgeDistance.y), 0.0);\n      return outside + inside;\n    }\n\n    float sdRoundedRect(vec2 localCoord, vec2 size, vec4 radii) {\n      float sd = sdRectangle(localCoord, size);\n      if (localCoord.x < radii.x && localCoord.y < radii.x) {\n        sd = max(sd, length(localCoord - vec2(radii.x)) - radii.x);\n      }\n      if (localCoord.x > size.x - radii.y && localCoord.y < radii.y) {\n        sd = max(sd, length(localCoord - vec2(size.x - radii.y, radii.y)) - radii.y);\n      }\n      if (localCoord.x > size.x - radii.z && localCoord.y > size.y - radii.z) {\n        sd = max(\n          sd,\n          length(localCoord - vec2(size.x - radii.z, size.y - radii.z)) - radii.z\n        );\n      }\n      if (localCoord.x < radii.w && localCoord.y > size.y - radii.w) {\n        sd = max(sd, length(localCoord - vec2(radii.w, size.y - radii.w)) - radii.w);\n      }\n      return sd;\n    }\n\n    vec2 safeNormalize(vec2 value, vec2 fallback) {\n      float len = length(value);\n      return len > 0.0001 ? value / len : fallback;\n    }\n  \n\n    \n    vec4 reversedSmootherstep(vec4 t) {\n      t = clamp(t, 0.0, 1.0);\n      return vec4(1.0) - t * t * t * (t * (t * 6.0 - 15.0) + 10.0);\n    }\n\n    vec2 gradSdRectangle(vec2 localCoord, vec2 size, float blendWidth) {\n      vec4 edgeDistance = vec4(\n        -localCoord.x,\n        localCoord.x - size.x,\n        -localCoord.y,\n        localCoord.y - size.y\n      );\n      float maxDistance = max(\n        max(edgeDistance.x, edgeDistance.y),\n        max(edgeDistance.z, edgeDistance.w)\n      );\n      vec4 weights = reversedSmootherstep(\n        (vec4(maxDistance) - edgeDistance) / blendWidth\n      );\n      float totalWeight = dot(weights, vec4(1.0));\n      return vec2(weights.y - weights.x, weights.w - weights.z) /\n        max(totalWeight, 0.0001);\n    }\n\n    vec2 gradSdRoundedRect(vec2 localCoord, vec2 size, vec4 radii, float blendWidth) {\n      vec2 rectangleGradient = gradSdRectangle(localCoord, size, blendWidth);\n      vec2 topLeftDelta = min(localCoord - vec2(radii.x), vec2(0.0));\n      vec2 topRightDelta = vec2(\n        max(localCoord.x - (size.x - radii.y), 0.0),\n        min(localCoord.y - radii.y, 0.0)\n      );\n      vec2 bottomRightDelta = max(\n        localCoord - vec2(size.x - radii.z, size.y - radii.z),\n        vec2(0.0)\n      );\n      vec2 bottomLeftDelta = vec2(\n        min(localCoord.x - radii.w, 0.0),\n        max(localCoord.y - (size.y - radii.w), 0.0)\n      );\n      vec4 cornerWeights = vec4(\n        smootherstep(clamp(length(topLeftDelta) / max(radii.x, 0.0001), 0.0, 1.0)),\n        smootherstep(clamp(length(topRightDelta) / max(radii.y, 0.0001), 0.0, 1.0)),\n        smootherstep(clamp(length(bottomRightDelta) / max(radii.z, 0.0001), 0.0, 1.0)),\n        smootherstep(clamp(length(bottomLeftDelta) / max(radii.w, 0.0001), 0.0, 1.0))\n      );\n      vec2 cornerGradient = safeNormalize(\n        safeNormalize(topLeftDelta, rectangleGradient) * cornerWeights.x +\n          safeNormalize(topRightDelta, rectangleGradient) * cornerWeights.y +\n          safeNormalize(bottomRightDelta, rectangleGradient) * cornerWeights.z +\n          safeNormalize(bottomLeftDelta, rectangleGradient) * cornerWeights.w,\n        rectangleGradient\n      );\n      float cornerWeight = max(\n        max(cornerWeights.x, cornerWeights.y),\n        max(cornerWeights.z, cornerWeights.w)\n      );\n      return mix(rectangleGradient, cornerGradient, cornerWeight);\n    }\n\n  \n  ", str, str2);
        tb2.A(sbT, "\n\n    ", strD, "\n\n    ", str13);
        tb2.A(sbT, "\n\n    vec4 sampleDepth(vec2 coord) {\n      return content.eval(clampSample(coord));\n    }\n\n    ", strA, "\n\n    vec4 main(vec2 coord) {\n      vec2 localCoord = materialCoord(coord);\n      vec2 halfSize = materialSize * 0.5;\n      vec2 centeredCoord = localCoord - halfSize;\n      ", strP);
        tb2.A(sbT, "\n      float coverage = shapeCoverage(sd, sampleStep * 0.5);\n      if (coverage <= 0.0) return vec4(0.0);\n\n      float distToEdge = max(-sd, 0.0);\n      float shapeMask = edgeSoftness <= 0.0\n        ? 1.0\n        : smootherstep(clamp(distToEdge / max(edgeSoftness, 0.0001), 0.0, 1.0));\n      ", str3, "\n\n      float fieldWeight = ", str4);
        tb2.A(sbT, ";\n      float opticalDistance =\n        opticalDistanceFromSignedDistance(localCoord, sd, fieldWeight);\n      float heightNorm = surfaceHeightNormFromOpticalDistance(opticalDistance);\n      ", str5, "vec2 displacement = refractionDisplacement(\n        localCoord,\n        heightNorm,\n        edgeRefractionWidth >= 0.0 ? distToEdge : opticalDistance,\n        ", str14);
        tb2.A(sbT, ",\n        fieldWeight", str9, "\n      );\n      vec2 refractCoord = clampSample(", str8);
        tb2.A(sbT, ");\n\n      float cornerWeight = ", str19, ";\n      vec2 chromaOffset = ", str6);
        tb2.A(sbT, " * chromaticAberrationStrength * 0.5 * cornerWeight;\n      vec4 refractedCenterSample = sampleDepth(refractCoord);\n      vec3 refractedStraightColor =\n        sampleChroma(refractCoord, chromaOffset, refractedCenterSample);\n\n      float ambient = 1.0;\n      if (ambientResponse > 0.0) {\n        float clampedAmbientResponse = clamp(ambientResponse, 0.0, 1.0);\n        if (fresnelExponent == 0.0) {\n          ambient = 1.0 + clampedAmbientResponse;\n        } else {\n          vec2 gradient = surfaceLightingGradient(localCoord, sd, fieldWeight", str18, ");\n          vec3 shapeNormal = normalize(vec3(-gradient.x, -gradient.y, 1.0));\n          vec3 normal = shapeNormal;\n          if (contentNormalBlend > 0.0) {\n            vec3 contentNormal = computeContentNormal(refractCoord, refractedCenterSample);\n            normal = normalize(mix(shapeNormal, contentNormal, contentNormalBlend));\n          }\n          float fresnelBase = 1.0 - max(dot(normal, vec3(0.0, 0.0, 1.0)), 0.0);\n          float fresnel = fresnelExponent == 3.0\n            ? fresnelBase * fresnelBase * fresnelBase\n            : pow(fresnelBase, fresnelExponent);\n          ambient = mix(1.0, 1.0 + fresnel, clampedAmbientResponse);\n        }\n      }\n      vec3 opticalColor = refractedStraightColor;\n      vec3 gradedColor = applyColorGrading(\n        opticalColor,\n        ", str15);
        tb2.A(sbT, "\n      );\n      gradedColor = clamp(gradedColor, 0.0, 1.0);\n      ", str16, "\n      vec3 finalStraightColor = applyAmbient(tintedColor, ambient);\n      vec4 processedColor = premultiply(finalStraightColor, refractedCenterSample.a);\n      if (shapeMask >= 1.0) {\n        return processedColor.a > 0.0 ? processedColor * coverage : vec4(0.0);\n      }\n      vec4 baseSample = content.eval(clampSample(", str17);
        sbT.append("));\n      vec4 composedColor = mix(baseSample, processedColor, shapeMask);\n      return composedColor.a > 0.0 ? composedColor * coverage : vec4(0.0);\n    }\n  ");
        return sbT.toString();
    }

    public static String r(int i) {
        String str;
        String str2;
        String str3;
        String str4;
        boolean z2 = (i & 1) == 0;
        boolean z3 = (i & 2) == 0;
        boolean z4 = (i & 4) == 0;
        String strP = "";
        String strY = z2 ? y(true, false, false) : "";
        String str5 = z3 ? "" : "\n    vec2 clampSample(vec2 coord) {\n      return clamp(coord, vec2(0.5), sampleSize - vec2(0.5));\n    }\n    ";
        if (z4) {
            str = "\n    uniform float4 memberRects[4];\n    uniform float4 memberLayoutRects[4];\n    uniform float4 memberRadii[4];\n    uniform float memberSmoothing[4];\n    // Declared as float because AGSL does not support int uniforms.\n    uniform float memberCount;\n\n    float smoothMin(float a, float b, float k) {\n      if (k <= 0.0) return min(a, b);\n      float h = max(k - abs(a - b), 0.0) / k;\n      return min(a, b) - h * h * k * 0.25;\n    }\n\n    float memberSd(vec2 localCoord, float4 rect, float4 radii) {\n      return sdRoundedRect(localCoord - rect.xy, rect.zw, radii);\n    }\n\n    float shapeSd(vec2 localCoord) {\n      float d = memberSd(localCoord, memberRects[0], memberRadii[0]);\n      for (int i = 1; i < 4; i++) {\n        if (float(i) >= memberCount) break;\n        d = smoothMin(d, memberSd(localCoord, memberRects[i], memberRadii[i]), memberSmoothing[i]);\n      }\n      return d;\n    }\n\n    vec4 memberDistances(vec2 localCoord) {\n      vec4 d = vec4(0.0);\n      d[0] = memberSd(localCoord, memberRects[0], memberRadii[0]);\n      for (int i = 1; i < 4; i++) {\n        if (float(i) >= memberCount) break;\n        d[i] = memberSd(localCoord, memberRects[i], memberRadii[i]);\n      }\n      return d;\n    }\n\n    float shapeSdFromDistances(vec4 memberDistances) {\n      float d = memberDistances[0];\n      for (int i = 1; i < 4; i++) {\n        if (float(i) >= memberCount) break;\n        d = smoothMin(d, memberDistances[i], memberSmoothing[i]);\n      }\n      return d;\n    }\n\n    // Each member's share of the smooth minimum, independent of member order: members within the\n    // largest smoothing radius of the nearest one share it, and otherwise the nearest one wins.\n    vec4 memberWeightsFromDistances(vec4 d) {\n      float nearest = d[0];\n      float k = 0.001;\n      for (int i = 1; i < 4; i++) {\n        if (float(i) >= memberCount) break;\n        nearest = min(nearest, d[i]);\n        k = max(k, memberSmoothing[i]);\n      }\n      vec4 w = vec4(0.0);\n      float total = 0.0;\n      for (int i = 0; i < 4; i++) {\n        if (float(i) >= memberCount) break;\n        float share = max(k - (d[i] - nearest), 0.0);\n        w[i] = share * share;\n        total += w[i];\n      }\n      return w / max(total, 0.000001);\n    }\n\n    vec4 memberWeights(vec2 localCoord) {\n      return memberWeightsFromDistances(memberDistances(localCoord));\n    }\n\n    // Blends unpremultiplied colours in premultiplied space, so a transparent member fades out.\n    vec4 blendMemberColors(vec4 w, vec4 c0, vec4 c1, vec4 c2, vec4 c3) {\n      vec4 p = w.x * vec4(c0.rgb * c0.a, c0.a) + w.y * vec4(c1.rgb * c1.a, c1.a) +\n        w.z * vec4(c2.rgb * c2.a, c2.a) + w.w * vec4(c3.rgb * c3.a, c3.a);\n      return p.a > 0.0001 ? vec4(p.rgb / p.a, p.a) : vec4(0.0);\n    }\n\n    // The member with the largest share is the nearest one, as the shares fall with distance.\n    float4 nearestMemberRect(vec4 w) {\n      float4 rect = memberRects[0];\n      float largest = w[0];\n      for (int i = 1; i < 4; i++) {\n        if (float(i) >= memberCount) break;\n        if (w[i] > largest) {\n          largest = w[i];\n          rect = memberRects[i];\n        }\n      }\n      return rect;\n    }\n    \n    vec2 shapeGradientOver(vec2 localCoord, float step) {\n      float delta = max(step, 0.0001);\n      vec2 dx = vec2(delta, 0.0);\n      vec2 dy = vec2(0.0, delta);\n      return vec2(\n        shapeSd(localCoord + dx) - shapeSd(localCoord - dx),\n        shapeSd(localCoord + dy) - shapeSd(localCoord - dy)\n      ) * (0.5 / delta);\n    }\n\n    vec2 shapeGradient(vec2 localCoord) {\n      return shapeGradientOver(localCoord, sampleStep);\n    }\n\n    // Maps a field point back through each pressed member's press transform to its unpressed\n    // layout point, weighted by member ownership, so a pressed member samples the content it would\n    // sample drawn alone. An unpressed member maps every point to itself.\n    vec2 mergedSampleOffset(vec2 localCoord, vec4 w) {\n      vec2 offset = vec2(0.0);\n      for (int i = 0; i < 4; i++) {\n        if (float(i) >= memberCount) break;\n        vec4 rect = memberRects[i];\n        vec4 layoutRect = memberLayoutRects[i];\n        offset += w[i] * (layoutRect.xy + (localCoord - rect.xy) * (layoutRect.zw / rect.zw) - localCoord);\n      }\n      return offset;\n    }\n\n    // Normalized by the member's half size, so the press transform leaves it unchanged.\n    float memberCornerWeight(vec2 localCoord, vec4 w) {\n      float4 member = nearestMemberRect(w);\n      vec2 memberHalfSize = member.zw * 0.5;\n      vec2 memberCentered = localCoord - member.xy - memberHalfSize;\n      return abs(\n        (memberCentered.x * memberCentered.y) / max(memberHalfSize.x * memberHalfSize.y, 0.001)\n      );\n    }\n\n    // Each member caps displacement at half its own shortest side. Blending those caps by the\n    // members' field weights keeps a large member's cap away from a small one, and stays\n    // continuous across a bridge.\n    float mergeMaxDisplacement(vec4 w) {\n      float cap = 0.0;\n      for (int i = 0; i < 4; i++) {\n        if (float(i) >= memberCount) break;\n        cap += w[i] * min(memberRects[i].z, memberRects[i].w) * 0.5;\n      }\n      return cap;\n    }\n    ";
            str2 = "\n    uniform float2 memberOpticalPositions[4];\n    uniform float memberOpticalRadii[4];\n    uniform float memberRefractionMultipliers[4];\n    uniform float memberWhitePointDeltas[4];\n\n    uniform float4 memberStandaloneWeights;\n\n    vec2 mergedOpticalValues(vec2 localCoord, vec4 w) {\n      float multiplierDelta = 0.0;\n      float whitePointDelta = 0.0;\n      for (int i = 0; i < 4; i++) {\n        if (float(i) >= memberCount) break;\n        float normalized = distance(localCoord, memberOpticalPositions[i]) /\n          max(memberOpticalRadii[i], 0.0001);\n        float interactionWeight = 1.0 - smootherstep(clamp(normalized, 0.0, 1.0));\n        float weight = w[i] * interactionWeight;\n        multiplierDelta += weight * (memberRefractionMultipliers[i] - 1.0);\n        whitePointDelta += weight * memberWhitePointDeltas[i];\n      }\n      return vec2(clamp(1.0 + multiplierDelta, 0.0, 2.0), whitePointDelta);\n    }\n    ";
        } else {
            str = "";
            str2 = str;
        }
        String strD = D(z4);
        String str6 = z2 ? "\n    float interactionFalloff(vec2 coord) {\n      float normalized = distance(coord, interactionPosition) / max(interactionRadius, 0.0001);\n      return 1.0 - smootherstep(clamp(normalized, 0.0, 1.0));\n    }\n  " : "";
        String strC = C("localCoord", z4);
        if (z4) {
            str3 = "\n      vec4 w = memberWeights(localCoord);\n      float localizedRefractionMultiplier = mergedOpticalValues(localCoord, w).x;\n      ";
        } else {
            str3 = z2 ? "\n      float interactionWeight = interactionFalloff(coord);\n      float localizedRefractionMultiplier =\n        mix(1.0, interactionRefractionMultiplier, interactionWeight);\n      " : "";
        }
        String str7 = (z2 || z4) ? " * max(1.0, localizedRefractionMultiplier)" : "";
        String str8 = z4 ? "0.0" : "opticalFieldWeight()";
        if (z4) {
            str4 = !z3 ? "vec2 sampleOffset = mergedSampleOffset(localCoord, w);\n      vec2 sampleDisplacement;\n      " : "vec2 sampleDisplacement;\n      ";
        } else {
            str4 = "";
        }
        String str9 = (z2 || z4) ? "localizedRefractionMultiplier" : "1.0";
        String str10 = !z4 ? "" : ", w, sampleDisplacement";
        if (!z3) {
            strP = lra.p("vec2 refractCoord = clampSample(", z4 ? "coord + sampleOffset + sampleDisplacement" : "coord + displacement", ");");
        }
        String strC2 = C("refractedLocalCoord", z4);
        String str11 = z3 ? "return vec4(vec3(detailAlpha), detailAlpha);" : "\n      vec4 sharpSample = content.eval(refractCoord);\n      vec4 detailColor = sharpSample * (detailAlpha * coverage);\n      return detailColor.a > 0.0 ? detailColor : vec4(0.0);\n      ";
        StringBuilder sbT = tb2.t("\n    uniform shader content;\n    uniform float2 sampleSize;\n    uniform float2 materialOrigin;\n    uniform float2 materialSize;\n    uniform float sampleStep;\n    uniform float refractionStrength;\n    uniform float refractionFoldStrength;\n    uniform float edgeSoftness;\n    uniform float refractionHeight;\n    uniform float edgeRefractionWidth;\n    uniform vec4 cornerRadii;\n    // Declared as float because AGSL does not support int uniforms.\n    uniform float surfaceProfile;\n    uniform float refractionScale;\n    uniform float detailWidth;\n    uniform float detailIntensity;\n    uniform float detailVisibility;\n    ", strY, "\n\n    vec2 materialCoord(vec2 coord) { return coord - materialOrigin; }\n\n    ", str5, "\n\n    \n    \n    float shapeCoverage(float sd, float pixelWidth) {\n      // Pixel coverage is independent of the authored optical edge softness and density.\n      // sampleStep is two physical pixels expressed in the current working coordinates.\n      // Keep the transition inside the existing silhouette, including caller-applied clips.\n      return clamp(-sd / max(pixelWidth, 0.0001), 0.0, 1.0);\n    }\n\n    float smootherstep(float x) {\n      float t = clamp(x, 0.0, 1.0);\n      return t * t * t * (t * (t * 6.0 - 15.0) + 10.0);\n    }\n\n    float sdRectangle(vec2 localCoord, vec2 size) {\n      vec2 halfSize = size * 0.5;\n      vec2 edgeDistance = abs(localCoord - halfSize) - halfSize;\n      float outside = length(max(edgeDistance, 0.0));\n      float inside = min(max(edgeDistance.x, edgeDistance.y), 0.0);\n      return outside + inside;\n    }\n\n    float sdRoundedRect(vec2 localCoord, vec2 size, vec4 radii) {\n      float sd = sdRectangle(localCoord, size);\n      if (localCoord.x < radii.x && localCoord.y < radii.x) {\n        sd = max(sd, length(localCoord - vec2(radii.x)) - radii.x);\n      }\n      if (localCoord.x > size.x - radii.y && localCoord.y < radii.y) {\n        sd = max(sd, length(localCoord - vec2(size.x - radii.y, radii.y)) - radii.y);\n      }\n      if (localCoord.x > size.x - radii.z && localCoord.y > size.y - radii.z) {\n        sd = max(\n          sd,\n          length(localCoord - vec2(size.x - radii.z, size.y - radii.z)) - radii.z\n        );\n      }\n      if (localCoord.x < radii.w && localCoord.y > size.y - radii.w) {\n        sd = max(sd, length(localCoord - vec2(radii.w, size.y - radii.w)) - radii.w);\n      }\n      return sd;\n    }\n\n    vec2 safeNormalize(vec2 value, vec2 fallback) {\n      float len = length(value);\n      return len > 0.0001 ? value / len : fallback;\n    }\n  \n\n    \n    vec4 reversedSmootherstep(vec4 t) {\n      t = clamp(t, 0.0, 1.0);\n      return vec4(1.0) - t * t * t * (t * (t * 6.0 - 15.0) + 10.0);\n    }\n\n    vec2 gradSdRectangle(vec2 localCoord, vec2 size, float blendWidth) {\n      vec4 edgeDistance = vec4(\n        -localCoord.x,\n        localCoord.x - size.x,\n        -localCoord.y,\n        localCoord.y - size.y\n      );\n      float maxDistance = max(\n        max(edgeDistance.x, edgeDistance.y),\n        max(edgeDistance.z, edgeDistance.w)\n      );\n      vec4 weights = reversedSmootherstep(\n        (vec4(maxDistance) - edgeDistance) / blendWidth\n      );\n      float totalWeight = dot(weights, vec4(1.0));\n      return vec2(weights.y - weights.x, weights.w - weights.z) /\n        max(totalWeight, 0.0001);\n    }\n\n    vec2 gradSdRoundedRect(vec2 localCoord, vec2 size, vec4 radii, float blendWidth) {\n      vec2 rectangleGradient = gradSdRectangle(localCoord, size, blendWidth);\n      vec2 topLeftDelta = min(localCoord - vec2(radii.x), vec2(0.0));\n      vec2 topRightDelta = vec2(\n        max(localCoord.x - (size.x - radii.y), 0.0),\n        min(localCoord.y - radii.y, 0.0)\n      );\n      vec2 bottomRightDelta = max(\n        localCoord - vec2(size.x - radii.z, size.y - radii.z),\n        vec2(0.0)\n      );\n      vec2 bottomLeftDelta = vec2(\n        min(localCoord.x - radii.w, 0.0),\n        max(localCoord.y - (size.y - radii.w), 0.0)\n      );\n      vec4 cornerWeights = vec4(\n        smootherstep(clamp(length(topLeftDelta) / max(radii.x, 0.0001), 0.0, 1.0)),\n        smootherstep(clamp(length(topRightDelta) / max(radii.y, 0.0001), 0.0, 1.0)),\n        smootherstep(clamp(length(bottomRightDelta) / max(radii.z, 0.0001), 0.0, 1.0)),\n        smootherstep(clamp(length(bottomLeftDelta) / max(radii.w, 0.0001), 0.0, 1.0))\n      );\n      vec2 cornerGradient = safeNormalize(\n        safeNormalize(topLeftDelta, rectangleGradient) * cornerWeights.x +\n          safeNormalize(topRightDelta, rectangleGradient) * cornerWeights.y +\n          safeNormalize(bottomRightDelta, rectangleGradient) * cornerWeights.z +\n          safeNormalize(bottomLeftDelta, rectangleGradient) * cornerWeights.w,\n        rectangleGradient\n      );\n      float cornerWeight = max(\n        max(cornerWeights.x, cornerWeights.y),\n        max(cornerWeights.z, cornerWeights.w)\n      );\n      return mix(rectangleGradient, cornerGradient, cornerWeight);\n    }\n\n  \n  ");
        tb2.A(sbT, str, str2, "\n\n    ", strD);
        tb2.A(sbT, "\n\n    ", str6, "\n\n    vec4 main(vec2 coord) {\n      vec2 localCoord = materialCoord(coord);\n      float outputSd = ", strC);
        tb2.A(sbT, ";\n      float coverage = shapeCoverage(outputSd, sampleStep * 0.5);\n      if (coverage <= 0.0) return vec4(0.0);\n\n      float outputDistToEdge = max(-outputSd, 0.0);\n      ", str3, "\n      float sampleDiagonal = length(sampleSize);\n      float maxPossibleDisplacement = min(\n        abs(refractionScale * refractionStrength)", str7);
        tb2.A(sbT, ",\n        sampleDiagonal\n      );\n      if (outputDistToEdge > detailWidth + maxPossibleDisplacement) return vec4(0.0);\n\n      float fieldWeight = ", str8, ";\n      float opticalDistance =\n        opticalDistanceFromSignedDistance(localCoord, outputSd, fieldWeight);\n      float heightNorm = surfaceHeightNormFromOpticalDistance(opticalDistance);\n      ", str4);
        tb2.A(sbT, "vec2 displacement = refractionDisplacement(\n        localCoord,\n        heightNorm,\n        edgeRefractionWidth >= 0.0 ? outputDistToEdge : opticalDistance,\n        ", str9, ",\n        fieldWeight", str10);
        tb2.A(sbT, "\n      );\n      ", strP, "\n      vec2 refractedLocalCoord = localCoord + displacement;\n      float refractedSd = ", strC2);
        return bjb.t(sbT, ";\n      float sourceDistToEdge = max(-refractedSd, 0.0);\n      float sourceShapeMask = edgeSoftness <= 0.0\n        ? 1.0\n        : smootherstep(clamp(sourceDistToEdge / max(edgeSoftness, 0.0001), 0.0, 1.0));\n      float detailRamp = max(detailWidth * 0.25, 0.0001);\n      float innerEnvelope = smootherstep(\n        clamp((sourceDistToEdge - detailWidth * 0.5) / detailRamp, 0.0, 1.0)\n      );\n      float outerEnvelope = 1.0 - smootherstep(\n        clamp(sourceDistToEdge / max(detailWidth, 0.0001), 0.0, 1.0)\n      );\n      float detailAlpha = sourceShapeMask * innerEnvelope * outerEnvelope * detailIntensity * detailVisibility;\n      if (detailAlpha <= 0.0) return vec4(0.0);\n\n      ", str11, "\n    }\n  ");
    }

    public static String s(boolean z2) {
        String str = !z2 ? "" : "\n    uniform float4 memberRects[4];\n    uniform float4 memberLayoutRects[4];\n    uniform float4 memberRadii[4];\n    uniform float memberSmoothing[4];\n    // Declared as float because AGSL does not support int uniforms.\n    uniform float memberCount;\n\n    float smoothMin(float a, float b, float k) {\n      if (k <= 0.0) return min(a, b);\n      float h = max(k - abs(a - b), 0.0) / k;\n      return min(a, b) - h * h * k * 0.25;\n    }\n\n    float memberSd(vec2 localCoord, float4 rect, float4 radii) {\n      return sdRoundedRect(localCoord - rect.xy, rect.zw, radii);\n    }\n\n    float shapeSd(vec2 localCoord) {\n      float d = memberSd(localCoord, memberRects[0], memberRadii[0]);\n      for (int i = 1; i < 4; i++) {\n        if (float(i) >= memberCount) break;\n        d = smoothMin(d, memberSd(localCoord, memberRects[i], memberRadii[i]), memberSmoothing[i]);\n      }\n      return d;\n    }\n\n    vec4 memberDistances(vec2 localCoord) {\n      vec4 d = vec4(0.0);\n      d[0] = memberSd(localCoord, memberRects[0], memberRadii[0]);\n      for (int i = 1; i < 4; i++) {\n        if (float(i) >= memberCount) break;\n        d[i] = memberSd(localCoord, memberRects[i], memberRadii[i]);\n      }\n      return d;\n    }\n\n    float shapeSdFromDistances(vec4 memberDistances) {\n      float d = memberDistances[0];\n      for (int i = 1; i < 4; i++) {\n        if (float(i) >= memberCount) break;\n        d = smoothMin(d, memberDistances[i], memberSmoothing[i]);\n      }\n      return d;\n    }\n\n    // Each member's share of the smooth minimum, independent of member order: members within the\n    // largest smoothing radius of the nearest one share it, and otherwise the nearest one wins.\n    vec4 memberWeightsFromDistances(vec4 d) {\n      float nearest = d[0];\n      float k = 0.001;\n      for (int i = 1; i < 4; i++) {\n        if (float(i) >= memberCount) break;\n        nearest = min(nearest, d[i]);\n        k = max(k, memberSmoothing[i]);\n      }\n      vec4 w = vec4(0.0);\n      float total = 0.0;\n      for (int i = 0; i < 4; i++) {\n        if (float(i) >= memberCount) break;\n        float share = max(k - (d[i] - nearest), 0.0);\n        w[i] = share * share;\n        total += w[i];\n      }\n      return w / max(total, 0.000001);\n    }\n\n    vec4 memberWeights(vec2 localCoord) {\n      return memberWeightsFromDistances(memberDistances(localCoord));\n    }\n\n    // Blends unpremultiplied colours in premultiplied space, so a transparent member fades out.\n    vec4 blendMemberColors(vec4 w, vec4 c0, vec4 c1, vec4 c2, vec4 c3) {\n      vec4 p = w.x * vec4(c0.rgb * c0.a, c0.a) + w.y * vec4(c1.rgb * c1.a, c1.a) +\n        w.z * vec4(c2.rgb * c2.a, c2.a) + w.w * vec4(c3.rgb * c3.a, c3.a);\n      return p.a > 0.0001 ? vec4(p.rgb / p.a, p.a) : vec4(0.0);\n    }\n\n    // The member with the largest share is the nearest one, as the shares fall with distance.\n    float4 nearestMemberRect(vec4 w) {\n      float4 rect = memberRects[0];\n      float largest = w[0];\n      for (int i = 1; i < 4; i++) {\n        if (float(i) >= memberCount) break;\n        if (w[i] > largest) {\n          largest = w[i];\n          rect = memberRects[i];\n        }\n      }\n      return rect;\n    }\n    \n    vec2 shapeGradientOver(vec2 localCoord, float step) {\n      float delta = max(step, 0.0001);\n      vec2 dx = vec2(delta, 0.0);\n      vec2 dy = vec2(0.0, delta);\n      return vec2(\n        shapeSd(localCoord + dx) - shapeSd(localCoord - dx),\n        shapeSd(localCoord + dy) - shapeSd(localCoord - dy)\n      ) * (0.5 / delta);\n    }\n\n    vec2 shapeGradient(vec2 localCoord) {\n      return shapeGradientOver(localCoord, sampleStep);\n    }\n\n    // Maps a field point back through each pressed member's press transform to its unpressed\n    // layout point, weighted by member ownership, so a pressed member samples the content it would\n    // sample drawn alone. An unpressed member maps every point to itself.\n    vec2 mergedSampleOffset(vec2 localCoord, vec4 w) {\n      vec2 offset = vec2(0.0);\n      for (int i = 0; i < 4; i++) {\n        if (float(i) >= memberCount) break;\n        vec4 rect = memberRects[i];\n        vec4 layoutRect = memberLayoutRects[i];\n        offset += w[i] * (layoutRect.xy + (localCoord - rect.xy) * (layoutRect.zw / rect.zw) - localCoord);\n      }\n      return offset;\n    }\n\n    // Normalized by the member's half size, so the press transform leaves it unchanged.\n    float memberCornerWeight(vec2 localCoord, vec4 w) {\n      float4 member = nearestMemberRect(w);\n      vec2 memberHalfSize = member.zw * 0.5;\n      vec2 memberCentered = localCoord - member.xy - memberHalfSize;\n      return abs(\n        (memberCentered.x * memberCentered.y) / max(memberHalfSize.x * memberHalfSize.y, 0.001)\n      );\n    }\n\n    // Each member caps displacement at half its own shortest side. Blending those caps by the\n    // members' field weights keeps a large member's cap away from a small one, and stays\n    // continuous across a bridge.\n    float mergeMaxDisplacement(vec4 w) {\n      float cap = 0.0;\n      for (int i = 0; i < 4; i++) {\n        if (float(i) >= memberCount) break;\n        cap += w[i] * min(memberRects[i].z, memberRects[i].w) * 0.5;\n      }\n      return cap;\n    }\n    ";
        String strC = C("localCoord", z2);
        String strU = u("localCoord - vec2(sampleStep, 0.0)", z2);
        String strU2 = u("localCoord + vec2(sampleStep, 0.0)", z2);
        String strU3 = u("localCoord - vec2(0.0, sampleStep)", z2);
        String strU4 = u("localCoord + vec2(0.0, sampleStep)", z2);
        StringBuilder sbT = tb2.t("\n    uniform shader content;\n    uniform float2 sampleSize;\n    uniform float2 materialOrigin;\n    uniform float2 materialSize;\n    uniform float sampleStep;\n    uniform vec4 cornerRadii;\n    uniform float specularIntensity;\n    layout(color) uniform vec4 edgeShadow;\n    uniform float specularExponent;\n    uniform float edgeSoftness;\n    uniform float2 lightPosition;\n\n    vec2 materialCoord(vec2 coord) { return coord - materialOrigin; }\n\n    vec2 clampMaterial(vec2 coord) {\n      return clamp(coord, vec2(0.0), materialSize);\n    }\n\n    \n    float shapeCoverage(float sd, float pixelWidth) {\n      // Pixel coverage is independent of the authored optical edge softness and density.\n      // sampleStep is two physical pixels expressed in the current working coordinates.\n      // Keep the transition inside the existing silhouette, including caller-applied clips.\n      return clamp(-sd / max(pixelWidth, 0.0001), 0.0, 1.0);\n    }\n\n    float smootherstep(float x) {\n      float t = clamp(x, 0.0, 1.0);\n      return t * t * t * (t * (t * 6.0 - 15.0) + 10.0);\n    }\n\n    float sdRectangle(vec2 localCoord, vec2 size) {\n      vec2 halfSize = size * 0.5;\n      vec2 edgeDistance = abs(localCoord - halfSize) - halfSize;\n      float outside = length(max(edgeDistance, 0.0));\n      float inside = min(max(edgeDistance.x, edgeDistance.y), 0.0);\n      return outside + inside;\n    }\n\n    float sdRoundedRect(vec2 localCoord, vec2 size, vec4 radii) {\n      float sd = sdRectangle(localCoord, size);\n      if (localCoord.x < radii.x && localCoord.y < radii.x) {\n        sd = max(sd, length(localCoord - vec2(radii.x)) - radii.x);\n      }\n      if (localCoord.x > size.x - radii.y && localCoord.y < radii.y) {\n        sd = max(sd, length(localCoord - vec2(size.x - radii.y, radii.y)) - radii.y);\n      }\n      if (localCoord.x > size.x - radii.z && localCoord.y > size.y - radii.z) {\n        sd = max(\n          sd,\n          length(localCoord - vec2(size.x - radii.z, size.y - radii.z)) - radii.z\n        );\n      }\n      if (localCoord.x < radii.w && localCoord.y > size.y - radii.w) {\n        sd = max(sd, length(localCoord - vec2(radii.w, size.y - radii.w)) - radii.w);\n      }\n      return sd;\n    }\n\n    vec2 safeNormalize(vec2 value, vec2 fallback) {\n      float len = length(value);\n      return len > 0.0001 ? value / len : fallback;\n    }\n  ", str, "\n\n    float materialSdf(vec2 localCoord) {\n      return ", strC, ";\n    }\n\n    vec2 sdfGradient(vec2 localCoord) {\n      float left = materialSdf(");
        tb2.A(sbT, strU, ");\n      float right = materialSdf(", strU2, ");\n      float up = materialSdf(");
        return cg5.r(sbT, strU3, ");\n      float down = materialSdf(", strU4, ");\n      return vec2(right - left, down - up) * (0.5 / max(sampleStep, 0.0001));\n    }\n\n    vec4 main(vec2 coord) {\n      vec2 localCoord = materialCoord(coord);\n      float sd = materialSdf(localCoord);\n      float coverage = shapeCoverage(sd, sampleStep * 0.5);\n      if (coverage <= 0.0) return vec4(0.0);\n\n      float edgeWidth = max(edgeSoftness, sampleStep);\n      float edge = 1.0 - smootherstep(clamp(-sd / max(edgeWidth, 0.0001), 0.0, 1.0));\n      if (edge <= 0.0) return vec4(0.0);\n      vec2 gradient = sdfGradient(localCoord);\n      vec3 normal = normalize(vec3(-gradient.x, -gradient.y, 1.0));\n      vec2 lightDirection2D = safeNormalize(lightPosition - localCoord, vec2(0.0, -1.0));\n      vec3 lightDirection = normalize(vec3(lightDirection2D, 1.0));\n      float specularBase = max(dot(normal, lightDirection), 0.0);\n      float specular = specularExponent == 0.0 ? 1.0 : pow(specularBase, specularExponent);\n      float specularAlpha = specular * specularIntensity * edge;\n      float shadowAlpha = edgeShadow.a * edge;\n      float alpha = specularAlpha + shadowAlpha * (1.0 - specularAlpha);\n      vec3 color = vec3(specularAlpha) + edgeShadow.rgb * shadowAlpha * (1.0 - specularAlpha);\n      return alpha > 0.0 ? vec4(color, alpha) * coverage : vec4(0.0);\n    }\n  ");
    }

    public static String u(String str, boolean z2) {
        return z2 ? str : lra.p("clampMaterial(", str, ")");
    }

    public static f63 v() {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        return new f63(new eaa(null), taa.t, false, false, false, false, -1L, -1L, ql2.D1(linkedHashSet));
    }

    public static void x(Context context, wv0 wv0Var) {
        context.getClass();
        wv0Var.getClass();
        lpa lpaVar = new lpa(BackgroundSyncWorker.class);
        lpaVar.c.j = v();
        k3b[] k3bVarArr = {new k3b("backend", wv0Var.name())};
        kn3 kn3Var = new kn3((byte) 0);
        k3b k3bVar = k3bVarArr[0];
        kn3Var.c((String) k3bVar.q, k3bVar.t);
        mpa mpaVar = (mpa) ((lpa) ((lpa) ((lpa) lpaVar.h(kn3Var.b())).e(k31.q, 30L, TimeUnit.SECONDS)).a("cinopsys_bg_sync")).b();
        gck gckVarE = gck.e(context);
        gckVarE.getClass();
        gckVarE.d(bjb.p("cinopsys_bg_sync_", wv0Var.name()), y05.t, mpaVar);
    }

    public static String y(boolean z2, boolean z3, boolean z4) {
        return tb2.q(tb2.t("\n    uniform float2 interactionPosition;\n    uniform float interactionRadius;\n    ", z2 ? "uniform float interactionRefractionMultiplier;" : "", "\n    ", z3 ? "uniform float interactionWhitePointDelta;" : "", "\n    "), z4 ? "uniform float interactionLightingIntensity;" : "", "\n  ");
    }

    public static yd6 z(List list) {
        ArrayList arrayListW = tb2.w(list);
        for (Object obj : list) {
            if (((vtg) obj).j() == wh9.t) {
                arrayListW.add(obj);
            }
        }
        ArrayList arrayList = new ArrayList(rl2.t0(arrayListW, 10));
        int size = arrayListW.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj2 = arrayListW.get(i2);
            i2++;
            arrayList.add(new aob(null, null, null, null, null, new vyh(ul8.c0(((vtg) obj2).b())), null, 65503));
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj3 : list) {
            if (((vtg) obj3).j() == wh9.u) {
                arrayList2.add(obj3);
            }
        }
        ArrayList arrayList3 = new ArrayList(rl2.t0(arrayList2, 10));
        int size2 = arrayList2.size();
        int i3 = 0;
        while (i3 < size2) {
            Object obj4 = arrayList2.get(i3);
            i3++;
            arrayList3.add(new aob(null, null, null, null, null, new vyh(ul8.c0(((vtg) obj4).b())), null, 65503));
        }
        ArrayList arrayList4 = new ArrayList();
        for (Object obj5 : list) {
            if (((vtg) obj5).j() == wh9.v) {
                arrayList4.add(obj5);
            }
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int size3 = arrayList4.size();
        while (i < size3) {
            Object obj6 = arrayList4.get(i);
            i++;
            String strB = ((vtg) obj6).b();
            Object objU = linkedHashMap.get(strB);
            if (objU == null) {
                objU = cg5.u(strB, linkedHashMap);
            }
            ((List) objU).add(obj6);
        }
        ArrayList arrayList5 = new ArrayList(linkedHashMap.size());
        Iterator it = linkedHashMap.entrySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Map.Entry entry = (Map.Entry) it.next();
            String str = (String) entry.getKey();
            List list2 = (List) entry.getValue();
            vyh vyhVar = new vyh(ul8.c0(str));
            ArrayList arrayList6 = new ArrayList();
            Iterator it2 = list2.iterator();
            while (it2.hasNext()) {
                Integer numQ = ((vtg) it2.next()).q();
                pob pobVar = numQ != null ? new pob(numQ.intValue(), null, null, null, null, null, 4094) : null;
                if (pobVar != null) {
                    arrayList6.add(pobVar);
                }
            }
            arrayList5.add(new aob(null, null, null, null, null, vyhVar, arrayList6, 65247));
        }
        ArrayList arrayListF1 = ql2.f1(arrayList3, arrayList5);
        if (arrayList.isEmpty()) {
            arrayList = null;
        }
        return new yd6(arrayList, arrayListF1.isEmpty() ? null : arrayListF1);
    }

    public final void E(String str) {
        if (t(2)) {
            Log.v("FirebaseCrashlytics", str, null);
        }
    }

    public final void F(Exception exc, String str) {
        if (t(5)) {
            Log.w("FirebaseCrashlytics", str, exc);
        }
    }

    @Override // defpackage.de0, defpackage.ge0
    public final float a() {
        return 0.0f;
    }

    @Override // defpackage.zdg
    public final void b(ydg ydgVar) {
        ydgVar.clear();
    }

    @Override // defpackage.q9e
    public final Object d() {
        return new t3a(true);
    }

    @Override // defpackage.de0
    public final void e(w04 w04Var, int i, int[] iArr, eh7 eh7Var, int[] iArr2) {
        if (eh7Var == eh7.q) {
            jn4.Y(i, iArr, iArr2, false);
        } else {
            jn4.Y(i, iArr, iArr2, true);
        }
    }

    @Override // defpackage.q9e
    public final void f(Object obj, eoi eoiVar) {
        rv5 rv5VarA;
        Map mapA = ((t3a) obj).a();
        tpb tpbVarN = vpb.n();
        for (Map.Entry entry : mapA.entrySet()) {
            qpb qpbVar = (qpb) entry.getKey();
            Object value = entry.getValue();
            String str = qpbVar.a;
            if (value instanceof Boolean) {
                ypb ypbVarV = zpb.v();
                boolean zBooleanValue = ((Boolean) value).booleanValue();
                ypbVarV.c();
                ((zpb) ypbVarV.t).w(zBooleanValue);
                rv5VarA = ypbVarV.a();
            } else if (value instanceof Float) {
                ypb ypbVarV2 = zpb.v();
                float fFloatValue = ((Number) value).floatValue();
                ypbVarV2.c();
                ((zpb) ypbVarV2.t).z(fFloatValue);
                rv5VarA = ypbVarV2.a();
            } else if (value instanceof Double) {
                ypb ypbVarV3 = zpb.v();
                double dDoubleValue = ((Number) value).doubleValue();
                ypbVarV3.c();
                ((zpb) ypbVarV3.t).y(dDoubleValue);
                rv5VarA = ypbVarV3.a();
            } else if (value instanceof Integer) {
                ypb ypbVarV4 = zpb.v();
                int iIntValue = ((Number) value).intValue();
                ypbVarV4.c();
                ((zpb) ypbVarV4.t).A(iIntValue);
                rv5VarA = ypbVarV4.a();
            } else if (value instanceof Long) {
                ypb ypbVarV5 = zpb.v();
                long jLongValue = ((Number) value).longValue();
                ypbVarV5.c();
                ((zpb) ypbVarV5.t).B(jLongValue);
                rv5VarA = ypbVarV5.a();
            } else if (value instanceof String) {
                ypb ypbVarV6 = zpb.v();
                ypbVarV6.c();
                ((zpb) ypbVarV6.t).C((String) value);
                rv5VarA = ypbVarV6.a();
            } else if (value instanceof Set) {
                ypb ypbVarV7 = zpb.v();
                wpb wpbVarO = xpb.o();
                wpbVarO.c();
                ((xpb) wpbVarO.t).l((Set) value);
                ypbVarV7.c();
                ((zpb) ypbVarV7.t).D((xpb) wpbVarO.a());
                rv5VarA = ypbVarV7.a();
            } else {
                if (!(value instanceof byte[])) {
                    ds.r("PreferencesSerializer does not support type: ".concat(value.getClass().getName()));
                    return;
                }
                ypb ypbVarV8 = zpb.v();
                byte[] bArr = (byte[]) value;
                try {
                    vt1 vt1VarD = st1.d(bArr, 0, bArr.length);
                    ypbVarV8.c();
                    ((zpb) ypbVarV8.t).x(vt1VarD);
                    rv5VarA = ypbVarV8.a();
                } catch (p87 e) {
                    throw new AssertionError("Expected no InvalidProtocolBufferException as data UTF8 validity is not checked.", e);
                }
            }
            tpbVarN.getClass();
            Objects.requireNonNull(str);
            tpbVarN.c();
            ((vpb) tpbVarN.t).m().put(str, (zpb) rv5VarA);
        }
        vpb vpbVar = (vpb) tpbVarN.a();
        int iA = vpbVar.a(null);
        if (iA > 4096) {
            iA = 4096;
        }
        bz bzVar = new bz();
        bzVar.e = eoiVar;
        if (iA < 0) {
            ds.i("bufferSize must be >= 0");
            throw null;
        }
        int iMax = Math.max(iA, 20);
        bzVar.d = new byte[iMax];
        bzVar.a = iMax;
        vpbVar.k(bzVar);
        if (bzVar.b > 0) {
            bzVar.j();
        }
    }

    @Override // defpackage.vw2
    public final Object g(v70 v70Var) {
        Object objG = v70Var.g(new plc(u11.class, Executor.class));
        objG.getClass();
        return e77.w((Executor) objG);
    }

    @Override // defpackage.q9e
    public final Object h(FileInputStream fileInputStream) throws rc3 {
        byte[] bArr;
        try {
            vpb vpbVarO = vpb.o(fileInputStream);
            t3a t3aVar = new t3a(false);
            rpb[] rpbVarArr = (rpb[]) Arrays.copyOf(new rpb[0], 0);
            t3aVar.b();
            if (rpbVarArr.length > 0) {
                rpb rpbVar = rpbVarArr[0];
                throw null;
            }
            Map mapL = vpbVarO.l();
            mapL.getClass();
            for (Map.Entry entry : mapL.entrySet()) {
                String str = (String) entry.getKey();
                zpb zpbVar = (zpb) entry.getValue();
                str.getClass();
                zpbVar.getClass();
                int iU = zpbVar.u();
                switch (iU == 0 ? -1 : spb.a[lra.E(iU)]) {
                    case -1:
                        throw new rc3("Value case is null.", null);
                    case 0:
                    default:
                        qp3.c();
                        return null;
                    case 1:
                        t3aVar.f(new qpb(str), Boolean.valueOf(zpbVar.l()));
                        break;
                    case 2:
                        t3aVar.f(new qpb(str), Float.valueOf(zpbVar.p()));
                        break;
                    case 3:
                        t3aVar.f(new qpb(str), Double.valueOf(zpbVar.o()));
                        break;
                    case 4:
                        t3aVar.f(new qpb(str), Integer.valueOf(zpbVar.q()));
                        break;
                    case 5:
                        t3aVar.f(new qpb(str), Long.valueOf(zpbVar.r()));
                        break;
                    case 6:
                        t3aVar.f(new qpb(str), zpbVar.s());
                        break;
                    case 7:
                        qpb qpbVar = new qpb(str);
                        j67 j67VarN = zpbVar.t().n();
                        j67VarN.getClass();
                        t3aVar.f(qpbVar, ql2.D1(j67VarN));
                        break;
                    case 8:
                        qpb qpbVar2 = new qpb(str);
                        st1 st1VarM = zpbVar.m();
                        int size = st1VarM.size();
                        if (size == 0) {
                            bArr = m67.a;
                        } else {
                            byte[] bArr2 = new byte[size];
                            st1VarM.e(size, bArr2);
                            bArr = bArr2;
                        }
                        t3aVar.f(qpbVar2, bArr);
                        break;
                    case 9:
                        throw new rc3("Value not set.", null);
                }
            }
            return t3aVar.h();
        } catch (p87 e) {
            throw new rc3("Unable to parse preferences proto. Consider providing a CorruptionHandler to the DataStore factory to handle such scenarios.", e);
        }
    }

    @Override // defpackage.djd
    public final bjd i(String str) {
        str.getClass();
        SQLiteDatabase sQLiteDatabaseOpenOrCreateDatabase = SQLiteDatabase.openOrCreateDatabase(str, (SQLiteDatabase.CursorFactory) null);
        sQLiteDatabaseOpenOrCreateDatabase.getClass();
        return new ngg(new rr5(sQLiteDatabaseOpenOrCreateDatabase));
    }

    @Override // defpackage.zdg
    public final boolean j(Object obj, Object obj2) {
        return false;
    }

    @Override // defpackage.fzf
    public final boolean k(Object obj, Object obj2) {
        return obj == obj2;
    }

    @Override // defpackage.ge0
    public final void l(w04 w04Var, int i, int[] iArr, int[] iArr2) {
        jn4.Y(i, iArr, iArr2, false);
    }

    @Override // defpackage.djd
    public final boolean n() {
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.vh2
    public final void p(jn6 jn6Var, ojg ojgVar) {
        byte b = 3;
        ja3 ja3Var = null;
        switch (this.q) {
            case 16:
                jn6Var.v.f(ap6.j, new sy3((wt5) ojgVar, ja3Var, b));
                break;
            case 17:
                jn6Var.x.f(ap6.t, new y8e((vt5) ojgVar, ja3Var, (byte) 0));
                break;
            case 18:
                jn6Var.v.f(ap6.i, new y8e((vt5) ojgVar, ja3Var, (byte) 1));
                break;
            default:
                jn6Var.w.f(ap6.p, new jl((xt5) ojgVar, ja3Var, b));
                break;
        }
    }

    public final boolean t(int i) {
        return 4 <= i || Log.isLoggable("FirebaseCrashlytics", i);
    }

    public final String toString() {
        switch (this.q) {
            case 5:
                return "{}";
            case 15:
                return "ReferentialEqualityPolicy";
            case 25:
                return "Arrangement#SpaceBetween";
            default:
                return super.toString();
        }
    }

    public final void w(String str) {
        if (t(3)) {
            Log.d("FirebaseCrashlytics", str, null);
        }
    }
}
