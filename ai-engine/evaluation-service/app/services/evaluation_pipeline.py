import logging
from typing import Dict, Any
from app.services.nlp_models import nlp_engine

logger = logging.getLogger(__name__)

class EvaluationPipeline:
    @staticmethod
    def evaluate_answer(student_text: str, answer_key: str, rubric: Dict[str, Any]) -> Dict[str, Any]:
        """Hybrid 5-Layer Evaluation Strategy"""
        logger.info("Starting hybrid evaluation pipeline")
        
        # Layer 1: Rule-Based
        word_count = len(student_text.split())
        req_words = rubric.get("min_words", 0) if rubric else 0
        rule_score = 1.0 if req_words == 0 or word_count >= req_words else (word_count / req_words)
        
        # Layer 2: Semantic Similarity
        semantic_score = nlp_engine.compute_similarity(student_text, answer_key)
        
        # Layer 3: Concept Detection
        expected_entities = set(nlp_engine.setup_entities(answer_key))
        found_entities = set(nlp_engine.setup_entities(student_text))
        concept_score = 1.0
        if expected_entities:
            concept_score = len(expected_entities.intersection(found_entities)) / len(expected_entities)
            
        # Layer 4: Context
        context_score = 0.85 if semantic_score > 0.5 else 0.4 
        
        # Layer 5: Confidence & Ensemble Math
        ensemble_score = (
            (rule_score * 0.1) + 
            (semantic_score * 0.5) + 
            (concept_score * 0.3) + 
            (context_score * 0.1)
        )
        
        confidence = 0.9 if semantic_score > 0.6 else 0.65
        
        feedback = "Good grasp of the concepts." if ensemble_score > 0.7 else "Needs review of core concepts."
        
        return {
            "score_multiplier": round(ensemble_score, 2),
            "feedback": feedback,
            "confidence": round(confidence, 2),
            "layers": {
                "rule": round(rule_score, 2),
                "semantic": round(semantic_score, 2),
                "concept": round(concept_score, 2),
                "context": round(context_score, 2)
            }
        }
