#version 330
#extension GL_ARB_separate_shader_objects : require

#include <minecraft:dynamictransforms.glsl>
#include <minecraft:globals.glsl>

uniform sampler2D Sampler0; // destination HDR color
uniform sampler2D Sampler1; // destination depth
uniform sampler2D Sampler2; // source depth before the portal is drawn

layout(location = 0) out vec4 fragColor;

void main() {
    vec2 uv = gl_FragCoord.xy / max(ScreenSize, vec2(1.0));
    // Test visibility at the portal surface, then transfer the actual
    // destination depth for the shader pack's distance-dependent effects.
    if (gl_FragCoord.z < texture(Sampler2, uv).r) discard;
    vec2 destUV = uv;
    if (ColorModulator.r < 0.0) destUV.x = 1.0 - destUV.x;
    fragColor = vec4(texture(Sampler0, destUV).rgb, 1.0);
    gl_FragDepth = texture(Sampler1, destUV).r;
}
